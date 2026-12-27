package com.example.mymod;

import com.inovactio.akumalib.api.professions.AkumaProfessions;
import com.inovactio.akumalib.api.professions.Profession;
import com.inovactio.akumalib.api.professions.ProfessionKind;
import com.inovactio.akumalib.api.professions.ProfessionUnlocks;
import com.inovactio.akumalib.api.professions.ProfessionXpBoostEffect;
import com.inovactio.akumalib.api.professions.ProfessionXpEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.registries.DeferredHolder;

public class MyProfessions {

    // --8<-- [start:main]
    public static final DeferredHolder<Profession, Profession> FISHER =
            MyContent.REGISTRY.registerProfession("Fisher",
                    () -> new Profession(ProfessionKind.GATHERING)
                            .withIcon(() -> new ItemStack(Items.FISHING_ROD))
                            .withPerk(5, "mymod.perk.fisher.bigger")
                            .withTitle(25, "mymod.title.fisher.25"));
    // --8<-- [end:main]

    public static final DeferredHolder<Profession, Profession> COOK =
            MyContent.REGISTRY.registerProfession("Cook", () -> new Profession(ProfessionKind.CRAFTING));

    // --8<-- [start:boost]
    /** 15 % more fishing XP for each level of the effect. */
    public static final DeferredHolder<MobEffect, ProfessionXpBoostEffect> APPETITE =
            MyContent.REGISTRY.registerEffect("Fisher's Appetite",
                    () -> new ProfessionXpBoostEffect(0x3A7BD5, FISHER, 0.15D));
    // --8<-- [end:boost]

    static void caught(ServerPlayer player) {
        // --8<-- [start:xp]
        AkumaProfessions.addXp(player, FISHER.get(), 25);    // on the server
        int level = AkumaProfessions.getLevel(player, FISHER.get());
        // --8<-- [end:xp]
    }

    static boolean may(Player player) {
        // --8<-- [start:may]
        return AkumaProfessions.canPractice(player, COOK.get());
        // --8<-- [end:may]
    }

    // --8<-- [start:event]
    /** Your listener, on the game's bus. */
    static void onXp(ProfessionXpEvent event) {
        // it comes for every trade: check yours
        if (event.getProfession() == FISHER.get() && event.getEntity().isInWater()) {
            event.setAmount(event.getAmount() * 2);
        }
    }
    // --8<-- [end:event]

    static void unlocks() {
        // --8<-- [start:unlock]
        // once: a line in the list of what the profession opens
        ProfessionUnlocks.register((server, out) -> out.accept(new ProfessionUnlocks.Unlock(
                FISHER.getId(), new ItemStack(Items.TROPICAL_FISH),
                Items.TROPICAL_FISH.getDescription(), "mymod.unlock.fish", 4)));
        // --8<-- [end:unlock]
    }
}
