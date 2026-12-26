package com.example.mymod;

import com.inovactio.akumalib.api.worlds.WorldMending;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.state.BlockState;

public class MendingExamples {

    static void mend() {
        // --8<-- [start:simple]
        // once, in your mod's constructor: 30 seconds after a place last changed
        WorldMending.watch(MyDungeon.LEVEL, "mymod_mending", 600,
                (level, pos) -> MyDungeon.stateAt(pos));    // what stood there at first
        // --8<-- [end:simple]
    }

    static void zones() {
        // --8<-- [start:zones]
        // each tower comes back whole, 5 minutes after the last player left it
        WorldMending.watch(MyDungeon.LEVEL, "mymod_mending", 6000, new WorldMending.Zones() {
            @Override
            public BlockState laid(ServerLevel level, BlockPos pos) {
                return MyDungeon.stateAt(pos);
            }

            /** From the place alone: read no block here. `null`: no tower. */
            @Override
            public String zone(ServerLevel level, BlockPos pos) {
                return MyDungeon.towerAt(pos);
            }
        });
        // --8<-- [end:zones]
    }
}
