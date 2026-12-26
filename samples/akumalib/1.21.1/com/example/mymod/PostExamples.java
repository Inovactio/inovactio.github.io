package com.example.mymod;

import com.inovactio.akumalib.api.worlds.SpawnPost;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;

public class PostExamples {

    // --8<-- [start:alone]
    private static final SpawnPost.Settings GUARDS =
            new SpawnPost.Settings("mymod:guard", 2, 600, false);
    private final SpawnPost post = new SpawnPost();

    /** Once a second, on the server. True: something must be saved. */
    boolean second(ServerLevel level, BlockPos pos) {
        // 48 blocks around, a floor up to 8 blocks under it, never renewed
        return this.post.second(level, pos, GUARDS, 48, 8, 0L);
    }
    // --8<-- [end:alone]
}
