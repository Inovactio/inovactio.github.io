package com.example.mymod;

import com.inovactio.akumalib.client.firstperson.FirstPersonLimbs;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import xyz.pixelatedw.mineminenomi.api.morph.HumanoidMorphModel;

public abstract class ClawsModel<T extends LivingEntity> extends HumanoidMorphModel<T> {

    public ClawsModel(ModelPart root) {
        super(root);
    }

    // --8<-- [start:arm]
    @Override
    public boolean renderFirstPersonArm(
            PoseStack stack, VertexConsumer vertex, int light, int overlay,
            float red, float green, float blue, float alpha, HumanoidArm side,
            boolean isLeg) {
        if (isLeg) {    // a Black Leg fighter sees a leg there
            return FirstPersonLimbs.leg(
                    this.getLeg(side), true, side, stack, vertex, light, overlay,
                    red, green, blue, alpha);
        }
        return FirstPersonLimbs.keptArm(
                this.getArm(side), null, side, stack, vertex, light, overlay,
                red, green, blue, alpha);
    }
    // --8<-- [end:arm]
}
