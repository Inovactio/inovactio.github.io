package com.example.mymod;

import com.inovactio.akumalib.api.entities.AkumaRolls;
import net.minecraft.world.entity.LivingEntity;

public class RollExample {

    static void roll(LivingEntity body) {
        // --8<-- [start:main]
        // 0, 1 or 2: always the same for this body in this world, on both sides
        int kind = AkumaRolls.pick(body, "mymod_horn_kind", 3);
        boolean scarred = AkumaRolls.chance(body, "mymod_scar", 0.25D);
        // --8<-- [end:main]
    }
}
