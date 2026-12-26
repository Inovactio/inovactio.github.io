package com.example.mymod;

import com.inovactio.akumalib.api.common.DoubleJumps;
import com.inovactio.akumalib.api.common.HeldInputs;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public class KeyExamples {

    static void client() {
        // --8<-- [start:watch]
        // in your client setup: when should the server hear of the right click?
        HeldInputs.watch(HeldInputs.Input.USE, player ->
                MyMorphs.BEAST.get().isActive(player) && player.getMainHandItem().isEmpty());
        // --8<-- [end:watch]
    }

    static void server(Player player) {
        // --8<-- [start:held]
        // on the server, each tick of the ability
        if (HeldInputs.isHeld(player, HeldInputs.Input.USE)) {
            // fire
        }
        // --8<-- [end:held]
    }

    static void doubleJump() {
        // --8<-- [start:jump]
        // once, in your mod's constructor
        DoubleJumps.register(ResourceLocation.fromNamespaceAndPath("mymod", "tail_kick"),
                player -> MyMorphs.HYBRID.get().isActive(player),    // who may
                player -> new Vec3(0.0, 0.75, 0.0),                  // the jump, in blocks a tick
                player -> player.serverLevel().playSound(null, player.blockPosition(),
                        SoundEvents.ENDER_DRAGON_FLAP, SoundSource.PLAYERS, 0.6F, 1.4F),
                0);
        // --8<-- [end:jump]
    }
}
