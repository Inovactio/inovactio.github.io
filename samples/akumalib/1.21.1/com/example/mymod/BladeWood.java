package com.example.mymod;

import com.inovactio.akumalib.api.worldgen.BladeForest;
import com.inovactio.akumalib.init.AkumaBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;

public class BladeWood {

    static void grow(ServerLevel level, BlockPos middle, int seed) {
        // --8<-- [start:main]
        BladeForest.KENJU.grow(-3, 3, -3, 3, seed, new BladeForest.Ground() {
            /** The block a trunk starts from, or `NO_TREE`. */
            @Override
            public int floor(int x, int z) {
                return level.getHeight(Heightmap.Types.WORLD_SURFACE,
                        middle.getX() + x, middle.getZ() + z);
            }

            /** Whether branches may spread over this column. */
            @Override
            public boolean roomy(int x, int z) {
                return true;
            }

            @Override
            public boolean empty(int x, int y, int z) {
                return level.isEmptyBlock(new BlockPos(middle.getX() + x, y, middle.getZ() + z));
            }

            /** The ground under the trunk, the trunk, the needles. */
            @Override
            public void set(int x, int y, int z, BladeForest.Part part) {
                BlockPos pos = new BlockPos(middle.getX() + x, y, middle.getZ() + z);
                level.setBlock(pos, switch (part) {
                    case SOIL -> Blocks.NETHERRACK.defaultBlockState();
                    case LOG -> AkumaBlocks.BLADE_LOG.get().defaultBlockState();
                    case NEEDLES -> AkumaBlocks.BLADE_LEAVES.get().defaultBlockState();
                }, 2);
            }
        });
        // --8<-- [end:main]
    }
}
