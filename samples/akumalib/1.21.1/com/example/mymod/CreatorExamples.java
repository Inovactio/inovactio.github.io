package com.example.mymod;

import com.inovactio.akumalib.api.creator.AkumaCreator;
import com.inovactio.akumalib.api.creator.CreatorTab;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class CreatorExamples {

    static void describe() {
        // --8<-- [start:describe]
        // once, in the common setup, on both sides
        AkumaCreator.describe(CreatorTab.RACE, MyRaces.LONGLEG.getId())
                .description(Component.translatable("race.mymod.longleg.description"))
                .stat(Component.literal("Height: 2.7 blocks"))
                .technique(MyAbilities.CLAW_STRIKE)
                .lockedUnless(player -> player.experienceLevel >= 30,
                        Component.literal("Needs 30 levels of experience"));
        // --8<-- [end:describe]
    }

    static void force() {
        // --8<-- [start:force]
        // on the client only: the tab shows this faction alone, and says why
        AkumaCreator.force(CreatorTab.FACTION, player -> new AkumaCreator.Forced(
                ResourceLocation.fromNamespaceAndPath("mineminenomi", "civilian"),
                Component.literal("Everybody starts as a civilian here")));
        // --8<-- [end:force]
    }
}
