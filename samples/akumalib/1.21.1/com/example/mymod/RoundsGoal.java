package com.example.mymod;

import com.inovactio.akumalib.api.entities.ai.WalkOntoGoal;
import net.minecraft.core.BlockPos;

// --8<-- [start:main]
public class RoundsGoal extends WalkOntoGoal {

    private final Guard guard;

    public RoundsGoal(Guard guard) {
        // its speed, its wait before another try, whether it walks a way that stops short
        super(guard, 0.85D, 40, false);
        this.guard = guard;
    }

    @Override
    public boolean canUse() {
        return this.guard.post() != null;
    }

    /** Asked every tick. `null`: nothing to do. */
    @Override
    protected BlockPos target() {
        return this.guard.post();
    }

    @Override
    protected void arrived(BlockPos post) {
        this.guard.nextPost();
    }
}
// --8<-- [end:main]
