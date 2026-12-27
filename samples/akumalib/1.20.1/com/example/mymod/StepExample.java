package com.example.mymod;

import com.inovactio.akumalib.util.SizedStep;
import net.minecraft.world.entity.LivingEntity;

public class StepExample {

    static void step(LivingEntity user) {
        // --8<-- [start:main]
        // half a block higher than a man steps, and as much more as the user is big
        double step = SizedStep.of(user, 0.5);
        // --8<-- [end:main]
    }
}
