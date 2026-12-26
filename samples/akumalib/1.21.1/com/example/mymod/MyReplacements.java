package com.example.mymod;

import com.inovactio.akumalib.api.fruits.FruitReplacements;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import xyz.pixelatedw.mineminenomi.abilities.kame.KameGuardPointAbility;
import xyz.pixelatedw.mineminenomi.init.ModFruits;

public class MyReplacements {

    static final ResourceLocation MINE = ResourceLocation.fromNamespaceAndPath("mymod", "kame_kame_no_mi");

    static void declare() {
        // --8<-- [start:declare]
        // in your mod's constructor. 100: when two addons replace it, the highest wins
        FruitReplacements.declare(
                ResourceLocation.parse("mineminenomi:kame_kame_no_mi"), MINE, 100);

        // your ability takes the place of the original one on the player's bar
        FruitReplacements.declareAbility(KameGuardPointAbility.INSTANCE, MyPoints.BEAST);
        // --8<-- [end:declare]
    }

    static void ask(Item fruit, ResourceLocation savedId) {
        // --8<-- [start:ask]
        // is it the Yami, or the fruit that replaces it?
        boolean yami = FruitReplacements.is(fruit, ModFruits.YAMI_YAMI_NO_MI.get());

        // the fruit that stands today for an id you saved
        ResourceLocation id = FruitReplacements.live(savedId);
        // --8<-- [end:ask]
    }

    static void items() {
        // --8<-- [start:item]
        FruitReplacements.declareItem(ResourceLocation.parse("mineminenomi:straw_doll"),
                ResourceLocation.fromNamespaceAndPath("mymod", "straw_doll"));
        // --8<-- [end:item]
    }
}
