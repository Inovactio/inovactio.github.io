package com.example.mymod;

import com.inovactio.akumalib.api.worlds.PocketGuests;
import com.inovactio.akumalib.worldgen.AkumaDimensionTravel;
import net.minecraft.core.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

public class TravelExamples {

    static void travel(ServerPlayer player, ServerLevel sky, BlockPos target) {
        // --8<-- [start:send]
        // some seconds before: the place is loaded
        AkumaDimensionTravel.preload(sky, target);

        // his boat and those in it go too. He arrives with this speed
        Entity arrived =
                AkumaDimensionTravel.send(player, sky, target, new Vec3(0.0D, 1.2D, 0.0D));

        // a push, in the same world. If he is in a boat, push the boat
        AkumaDimensionTravel.launch(player.getRootVehicle(), new Vec3(0.0D, 1.6D, 0.0D));
        // --8<-- [end:send]
    }

    static void place(LivingEntity target, ServerLevel arena, Vec3 spot) {
        // --8<-- [start:place]
        // standing still, at the nearest free place, looking to the south
        AkumaDimensionTravel.place(target, arena, spot, 0.0F);
        // --8<-- [end:place]
    }

    static void guests(MinecraftServer server, LivingEntity user, LivingEntity target, ServerLevel arena, Vec3 spot) {
        // --8<-- [start:guests]
        PocketGuests guests = PocketGuests.of(server, "mymod_arena");

        // going in: where he stands is noted, then you move him
        guests.take(target, user.getUUID(), arena.dimension(), false);
        AkumaDimensionTravel.place(target, arena, spot, 0.0F);

        // coming out: everybody this user took in goes back where he stood
        guests.bringBackAll(server, user.getUUID());
        // --8<-- [end:guests]
    }

    // --8<-- [start:back]
    /** Your listener, on the game's bus: he was away when the others came out. */
    static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        MinecraftServer server = event.getEntity().getServer();
        PocketGuests guests = PocketGuests.of(server, "mymod_arena");
        PocketGuests.Guest guest = guests.get(event.getEntity().getUUID());
        if (guest != null && guest.due) {
            guests.bringBack(server, guest);
        }
    }
    // --8<-- [end:back]
}
