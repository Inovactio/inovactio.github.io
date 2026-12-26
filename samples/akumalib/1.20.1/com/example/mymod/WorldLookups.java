package com.example.mymod;

import com.inovactio.akumalib.worldgen.OverworldLookup;
import com.inovactio.akumalib.worldgen.SteadyBiomes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biome;

public class WorldLookups {

    static void look(ServerLevel level, BlockPos pos, int x, int z) {
        // --8<-- [start:main]
        // from any dimension, on any thread, without loading a chunk
        boolean sea = OverworldLookup.is(x, z, BiomeTags.IS_OCEAN);
        double howMuchSea = OverworldLookup.coverage(x, z, BiomeTags.IS_OCEAN);    // 0 to 1
        long seed = OverworldLookup.seed();
        // --8<-- [end:main]
        // --8<-- [start:steady]
        Holder<Biome> biome = SteadyBiomes.at(level, pos);
        // --8<-- [end:steady]
    }
}
