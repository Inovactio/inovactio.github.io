package com.example.mymod;

import com.inovactio.akumalib.api.common.ChoiceScreens;
import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;

public class OutfitChoice {

    enum Outfit { SAILOR, COOK, SWORDSMAN }

    static final ResourceLocation SCREEN = ResourceLocation.fromNamespaceAndPath("mymod", "outfits");

    static boolean mayChoose(ServerPlayer player) { return true; }
    static void wear(Player player, Outfit outfit) { }
    static Outfit worn(Player player) { return Outfit.SAILOR; }

    static void register() {
        // --8<-- [start:register]
        // on the server, once: what a click does
        ChoiceScreens.register(SCREEN, (player, index) -> {
            if (!mayChoose(player)) {
                return false;    // asked again here: never trust the player's game
            }
            wear(player, Outfit.values()[index]);
            return true;
        });
        // --8<-- [end:register]
    }

    static void open(ServerPlayer player) {
        // --8<-- [start:open]
        List<ChoiceScreens.Choice> choices = List.of(
                new ChoiceScreens.Choice(Component.literal("Sailor"), Component.empty(), 0x2860C8,
                        List.of()),
                new ChoiceScreens.Choice(Component.literal("Cook"), Component.empty(), 0xC8282E,
                        List.of(MyAbilities.CLAW_STRIKE.getId())));
        ChoiceScreens.open(
                player, SCREEN, Component.literal("Outfits"), worn(player).ordinal(), choices);
        // --8<-- [end:open]
    }
}
