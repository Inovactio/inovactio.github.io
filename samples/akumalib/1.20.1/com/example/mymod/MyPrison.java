package com.example.mymod;

import com.inovactio.akumalib.api.factions.CivilianReturn;
import com.inovactio.akumalib.api.factions.Prisons;
import com.inovactio.akumalib.api.worlds.PocketGuests;
import com.inovactio.akumalib.worldgen.AkumaDimensionTravel;
import java.util.UUID;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.phys.Vec3;

// --8<-- [start:main]
public class MyPrison implements Prisons.Provider {

    private static final UUID WARDEN =
            UUID.fromString("5b0d3c1e-6f7a-4c53-9a35-3f3a3a8f2b10");
    /** A place of your dimension, with a floor under it. */
    private static final Vec3 CELL = new Vec3(0.5D, 64.0D, 0.5D);

    /** Who is inside, and where each was taken: saved with the world. */
    @Override
    public PocketGuests guests(MinecraftServer server) {
        return PocketGuests.of(server, "mymod_prison");
    }

    @Override
    public CivilianReturn.Refusal jail(ServerPlayer player) {
        ServerLevel prison = player.server.getLevel(MyDungeon.LEVEL);
        if (prison == null) {
            return CivilianReturn.Refusal.NO_PRISON;
        }
        PocketGuests.Guest guest = this.guests(player.server)
                .take(player, WARDEN, MyDungeon.LEVEL, false);
        if (guest == null) {
            return CivilianReturn.Refusal.JAILED;    // he is a prisoner already
        }
        guest.extra.putInt("Left", 10 * 1200);    // ten minutes
        this.guests(player.server).setDirty();
        AkumaDimensionTravel.place(player, prison, CELL, 0.0F);
        return CivilianReturn.Refusal.NONE;
    }

    /** Once a second, while he is in the game. False: he was not a prisoner. */
    @Override
    public boolean serve(ServerPlayer player, int ticks) {
        PocketGuests.Guest guest = this.guests(player.server).get(player.getUUID());
        if (guest == null) {
            return false;
        }
        int left = guest.extra.getInt("Left") - ticks;
        guest.extra.putInt("Left", left);
        this.guests(player.server).setDirty();
        if (left <= 0) {
            this.end(player, true);
        }
        return true;
    }

    @Override
    public boolean end(ServerPlayer player, boolean served) {
        PocketGuests.Guest guest = this.guests(player.server).get(player.getUUID());
        if (guest == null) {
            return false;
        }
        this.guests(player.server).bringBack(player.server, guest);
        if (served) {
            CivilianReturn.free(player);    // no longer a pirate
        }
        return true;
    }
}
// --8<-- [end:main]
