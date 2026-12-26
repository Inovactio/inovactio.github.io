package com.example.mymod;

import com.inovactio.akumalib.api.titles.AkumaTitles;
import com.inovactio.akumalib.api.titles.Title;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class TitleExamples {

    private static final ResourceLocation SKY_KING =
            ResourceLocation.fromNamespaceAndPath("mymod", "sky_king");

    static void register() {
        // --8<-- [start:register]
        // once, in the common setup
        AkumaTitles.register(
                Title.builder(SKY_KING, Component.translatable("mymod.title.sky_king"))
                .description(Component.translatable("mymod.title.sky_king.how"))
                .icon(() -> new ItemStack(Items.FEATHER))
                .build());
        // --8<-- [end:register]
    }

    static void grant(ServerPlayer player) {
        // --8<-- [start:grant]
        AkumaTitles.grant(player, SKY_KING);    // for good
        AkumaTitles.wear(player, SKY_KING);     // `null` takes it off
        // --8<-- [end:grant]
    }
}
