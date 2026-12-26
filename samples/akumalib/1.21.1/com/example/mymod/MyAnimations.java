package com.example.mymod;

import com.inovactio.akumalib.api.animations.BarrelRollAnimation;
import net.minecraft.resources.ResourceLocation;
import xyz.pixelatedw.mineminenomi.api.animations.Animation;
import xyz.pixelatedw.mineminenomi.api.animations.AnimationId;

// --8<-- [start:main]
public class MyAnimations {

    public static final AnimationId<ReachOutAnimation> REACH_OUT =
            register("reach_out", ReachOutAnimation::new);

    public static final AnimationId<BarrelRollAnimation> DEATH_ROLL =
            register("death_roll",
                    id -> new BarrelRollAnimation(id, 30.0F).setPivotY(1.05F));

    public static final AnimationId<BodyStretchAnimation> BODY_STRETCH =
            register("body_stretch", BodyStretchAnimation::new);

    private static <A extends Animation<?, ?>> AnimationId<A> register(
            String name, AnimationId.IAnimationFactory<A> factory) {
        return new AnimationId<>(
                ResourceLocation.fromNamespaceAndPath("mymod", name), factory);
    }

    /** Called from your mod's constructor, so that this class is loaded. */
    public static void init() {
    }
}
// --8<-- [end:main]
