package com.example.mymod;

import com.inovactio.akumalib.api.animations.Animation;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import xyz.pixelatedw.mineminenomi.api.animations.AnimationId;

// --8<-- [start:main]
public class BodyStretchAnimation extends Animation<LivingEntity, EntityModel<LivingEntity>> {

    public BodyStretchAnimation(AnimationId<BodyStretchAnimation> id) {
        super(id);
        this.setAnimationPostAngles(this::stretch);
        this.setAnimationAngles(this::angles);
    }

    private void stretch(
            LivingEntity entity, EntityModel<LivingEntity> model, PoseStack stack,
            MultiBufferSource buffer, int light, float partialTicks, float limbSwing,
            float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float peak =
                Mth.sin(Mth.clamp(this.getAnimationCompletion(), 0.0F, 1.0F) * Mth.PI);
        stack.scale(1.0F - 0.15F * peak, 1.0F, 1.0F + 0.5F * peak);
    }

    private void angles(
            LivingEntity entity, EntityModel<LivingEntity> model, float limbSwing,
            float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }
}
// --8<-- [end:main]
