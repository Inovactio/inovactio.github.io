package com.example.mymod;

import com.inovactio.akumalib.worldgen.AkumaCells;
import com.inovactio.akumalib.worldgen.AkumaFootprints;
import com.inovactio.akumalib.worldgen.OverworldLookup;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BiomeTags;

public class FootprintExample {

    // --8<-- [start:main]
    private static final ResourceLocation TOWERS =
            ResourceLocation.fromNamespaceAndPath("mymod", "towers");

    /** The filter of your grid: no tower too close to a more important feature. */
    private static final AkumaCells.Filter FILTER = (x, z) ->
            OverworldLookup.is(x, z, BiomeTags.IS_OCEAN)
                    && !AkumaFootprints.yields(TOWERS, OverworldLookup.seed(), x, z);

    /** In your mod's constructor. Its priority is 10, its radius 64 blocks. */
    static void register() {
        AkumaFootprints.register(AkumaFootprints.Footprint.of(
                TOWERS, 10, IslandGrid::grid, FILTER, 64));
    }
    // --8<-- [end:main]
}
