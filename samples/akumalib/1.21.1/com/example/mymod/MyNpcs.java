package com.example.mymod;

import com.inovactio.akumalib.util.AkumaRegistry;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredHolder;

public class MyNpcs {

    // --8<-- [start:type]
    public static final DeferredHolder<EntityType<?>, EntityType<Sentry>> SENTRY =
            MyContent.REGISTRY.registerEntityType("Sentry",
                    () -> AkumaRegistry
                            .<Sentry>createMobType(Sentry::new, MobCategory.CREATURE)
                            .build("mymod:sentry"));

    /** Empty: calling it from your mod's constructor is what loads this class in time. */
    public static void init() {
    }
    // --8<-- [end:type]
}
