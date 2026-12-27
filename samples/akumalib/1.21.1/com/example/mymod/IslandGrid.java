package com.example.mymod;

import com.inovactio.akumalib.worldgen.AkumaCells;
import com.inovactio.akumalib.worldgen.OverworldLookup;
import net.minecraft.tags.BiomeTags;

public class IslandGrid {

    // --8<-- [start:grid]
    /** Squares of 768 blocks, one in four with an island of 96 to 220 blocks of radius. */
    private static final AkumaCells ISLANDS = new AkumaCells(768, 0.25F, 96, 220);

    /** Only where the overworld has an ocean. */
    private static final AkumaCells.Filter AT_SEA =
            (x, z) -> OverworldLookup.is(x, z, BiomeTags.IS_OCEAN);

    /** 1 in the middle of an island, 0 outside. */
    static double strength(long seed, int x, int z) {
        return ISLANDS.mask(seed, x, z, AT_SEA);
    }

    /** What is drawn for the island at this place: the same answer everywhere, for ever. */
    static boolean isRich(long seed, int x, int z) {
        AkumaCells.Cell island = ISLANDS.featureAt(seed, x, z, AT_SEA);
        return island != null && island.random(1L).nextFloat() < 0.3F;
    }
    // --8<-- [end:grid]

    // --8<-- [start:sizes]
    /** Rich islands are bigger. */
    private static final AkumaCells SIZED = new AkumaCells(768, 0.25F, 96, 220)
            .withRadiusRule(cell -> cell.random(1L).nextFloat() < 0.3F ? 240 : cell.radius());
    // --8<-- [end:sizes]

    static AkumaCells grid() { return SIZED; }
    static AkumaCells.Filter atSea() { return AT_SEA; }
}
