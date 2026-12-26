package com.example.mymod;

import com.inovactio.akumalib.api.effects.DorikiGainEffect;
import com.inovactio.akumalib.util.AkumaCurrency;
import com.inovactio.akumalib.util.AkumaStats;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.registries.DeferredHolder;
import xyz.pixelatedw.mineminenomi.api.enums.Currency;
import xyz.pixelatedw.mineminenomi.api.enums.StatChangeSource;

public class MoneyExamples {

    static void doriki(ServerPlayer player) {
        // --8<-- [start:doriki]
        double doriki = AkumaStats.getDoriki(player);
        AkumaStats.addDoriki(player, 10.0D, StatChangeSource.QUEST);

        // a cyborg: how much was really added
        int added = AkumaStats.addCola(player, 75);
        // --8<-- [end:doriki]
    }

    static void belly(ServerPlayer player) {
        // --8<-- [start:belly]
        if (AkumaCurrency.take(player, Currency.BELLY, 500)) {
            player.addItem(new ItemStack(Items.BREAD));    // he paid
        }

        AkumaCurrency.give(player, Currency.BELLY, 1000);
        long balance = AkumaCurrency.get(player, Currency.BELLY);
        // --8<-- [end:belly]
    }

    // --8<-- [start:effect]
    /** 10 % more Doriki from fights for each level of the effect. */
    public static final DeferredHolder<MobEffect, DorikiGainEffect> FIGHTING_SPIRIT =
            MyContent.REGISTRY.registerEffect("Fighting Spirit",
                    () -> new DorikiGainEffect(0xC04030, 0.10D));
    // --8<-- [end:effect]
}
