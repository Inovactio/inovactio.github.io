package com.example.mymod;

import com.inovactio.akumalib.util.AkumaRegistry;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredHolder;

public class MyEntities {

    // --8<-- [start:bone]
    public static final DeferredHolder<EntityType<?>, EntityType<BoneProjectile>> BONE =
            MyContent.REGISTRY.registerEntityType("Bone",
                    () -> AkumaRegistry
                            .<BoneProjectile>createProjectileType(BoneProjectile::new)
                            .sized(0.75F, 0.25F)
                            .build("mymod:bone"));
    // --8<-- [end:bone]

    public static final DeferredHolder<EntityType<?>, EntityType<BladeProjectile>> BLADE =
            MyContent.REGISTRY.registerEntityType("Blade",
                    () -> AkumaRegistry.<BladeProjectile>createProjectileType(BladeProjectile::new)
                            .build("mymod:blade"));

    public static final DeferredHolder<EntityType<?>, EntityType<TransmutingShot>> TRANSMUTING_SHOT =
            MyContent.REGISTRY.registerEntityType("Transmuting Shot",
                    () -> AkumaRegistry.<TransmutingShot>createProjectileType(TransmutingShot::new)
                            .build("mymod:transmuting_shot"));

    public static final DeferredHolder<EntityType<?>, EntityType<SandFunnel>> SAND_FUNNEL =
            MyContent.REGISTRY.registerEntityType("Sand Funnel",
                    () -> AkumaRegistry.<SandFunnel>createEntityType(SandFunnel::new)
                            .sized(1.0F, 1.0F)
                            .build("mymod:sand_funnel"));

    public static final DeferredHolder<EntityType<?>, EntityType<MudSphere>> MUD_SPHERE =
            MyContent.REGISTRY.registerEntityType("Mud Sphere",
                    () -> AkumaRegistry.<MudSphere>createEntityType(MudSphere::new)
                            .build("mymod:mud_sphere"));

    public static final DeferredHolder<EntityType<?>, EntityType<SporeCopy>> SPORE_COPY =
            MyContent.REGISTRY.registerEntityType("Spore Copy",
                    () -> AkumaRegistry.<SporeCopy>createMobType(SporeCopy::new, MobCategory.MISC)
                            .build("mymod:spore_copy"));

    public static final DeferredHolder<EntityType<?>, EntityType<ClaySoldier>> CLAY_SOLDIER =
            MyContent.REGISTRY.registerEntityType("Clay Soldier",
                    () -> AkumaRegistry.<ClaySoldier>createMobType(ClaySoldier::new, MobCategory.MISC)
                            .build("mymod:clay_soldier"));

    public static void init() {
    }
}
