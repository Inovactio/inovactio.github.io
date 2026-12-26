package com.example.mymod;

import com.inovactio.akumalib.api.worlds.SpawnPost;
import com.inovactio.akumalib.api.worlds.SpawnPostBlockEntity;
import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

// --8<-- [start:main]
public class GuardPost extends SpawnPostBlockEntity {

    public static Supplier<BlockEntityType<GuardPost>> TYPE;

    public GuardPost(BlockPos pos, BlockState state) {
        super(TYPE.get(), pos, state);
    }

    /** How near a player wakes it. */
    @Override
    protected int radius() {
        return 48;
    }

    /** When nothing is written in the block: 2 guards, back after 30 seconds. */
    @Override
    protected SpawnPost.Settings fallback(ServerLevel level) {
        return new SpawnPost.Settings("mymod:guard", 2, 600, false);
    }
}
// --8<-- [end:main]
