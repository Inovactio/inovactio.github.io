package com.example.mymod;

import com.inovactio.akumalib.api.animations.Animation;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import xyz.pixelatedw.mineminenomi.api.animations.AnimationId;

// --8<-- [start:main]
public class ReachOutAnimation extends Animation<LivingEntity, HumanoidModel<LivingEntity>> {

    public ReachOutAnimation(AnimationId<ReachOutAnimation> id) {
        super(id);
        this.setAnimationAngles(this::angles);
    }

    private void angles(
            LivingEntity entity, HumanoidModel<LivingEntity> model, float limbSwing,
            float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        // 0 at the start, 1 at the end
        float t = Mth.clamp(this.getAnimationCompletion(), 0.0F, 1.0F);
        // fast, then slower
        float eased = 1.0F - (1.0F - t) * (1.0F - t);
        model.rightArm.xRot = Mth.lerp(eased, -20.0F, -90.0F) * Mth.DEG_TO_RAD;
    }
}
// --8<-- [end:main]
