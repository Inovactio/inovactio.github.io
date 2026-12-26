package com.example.mymod;

import com.inovactio.akumalib.api.common.Springs;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;

public class SpringLegs {

    // --8<-- [start:spring]
    /** Registered once, from code both sides load. */
    public static final Springs.Spring LEGS = Springs.register(
            Springs.Spring.of(ResourceLocation.fromNamespaceAndPath("mymod", "spring_legs"))
                    .restitution((entity, perfect) -> perfect ? 1.0 : 0.85)    // speed kept
                    .linger(30));    // off by itself, 30 ticks after the last bounce

    static void use(LivingEntity user) {
        Springs.on(user, LEGS);    // on the server; Springs.off(user) to stop
    }
    // --8<-- [end:spring]
}
