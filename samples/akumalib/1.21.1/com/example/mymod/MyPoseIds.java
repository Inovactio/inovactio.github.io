package com.example.mymod;

import com.inovactio.akumalib.api.animations.PoseAnimation;
import net.minecraft.resources.ResourceLocation;
import xyz.pixelatedw.mineminenomi.api.animations.AnimationId;

public class MyPoseIds {

    // --8<-- [start:id]
    public static final AnimationId<PoseAnimation> WAVE = new AnimationId<>(
            ResourceLocation.fromNamespaceAndPath("mymod", "wave"),
            id -> new PoseAnimation(id, MyPoses.ALL, "wave"));
    // --8<-- [end:id]
}
