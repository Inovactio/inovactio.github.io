package com.example.mymod;

import com.inovactio.akumalib.api.effects.ShortSight;
import net.minecraft.world.entity.LivingEntity;

public class SightExamples {

    static void blind(LivingEntity target) {
        // --8<-- [start:sight]
        ShortSight.apply(target, 3, 60);           // sees 3 blocks away, for 3 seconds
        ShortSight.apply(target, 8, 200, true);    // 8 blocks; Observation Haki sees through
        // --8<-- [end:sight]
    }
}
