package com.example.mymod;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.world.entity.LivingEntity;
import xyz.pixelatedw.mineminenomi.api.abilities.components.AnimationComponent;
import xyz.pixelatedw.mineminenomi.init.ModAnimations;

public class FormPoses {

    // --8<-- [start:choose]
    static void play(LivingEntity user, AnimationComponent animation) {
        if (MyMorphs.BEAST.get().isActive(user)) {
            animation.start(user, MyAnimations.BODY_STRETCH, 8);
        } else {
            animation.start(user, ModAnimations.POINT_RIGHT_ARM, 8);
        }
    }
    // --8<-- [end:choose]

    static void pivot(PoseStack stack, double pivotY, float angle) {
        // --8<-- [start:pivot]
        stack.translate(0.0, pivotY, 0.0);
        stack.mulPose(Axis.ZP.rotationDegrees(angle));
        stack.translate(0.0, -pivotY, 0.0);
        // --8<-- [end:pivot]
    }
}
