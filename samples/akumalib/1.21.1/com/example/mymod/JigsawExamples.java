package com.example.mymod;

import com.inovactio.akumalib.worldgen.AkumaJigsaw;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;

public class JigsawExamples {

    static void add() {
        // --8<-- [start:main]
        // once, in your mod's constructor. A placed feature, as likely as a piece of weight 1
        AkumaJigsaw.addFeature(
                ResourceLocation.fromNamespaceAndPath("mineminenomi", "sky_islands/town_deco"),
                ResourceKey.create(Registries.PLACED_FEATURE,
                        ResourceLocation.fromNamespaceAndPath("mymod", "golden_tree")),
                1);

        // a structure file of yours
        AkumaJigsaw.addTemplate(
                ResourceLocation.fromNamespaceAndPath("mineminenomi", "sky_islands/single_deco"),
                ResourceLocation.fromNamespaceAndPath("mymod", "orchard"),
                1);
        // --8<-- [end:main]
    }
}
