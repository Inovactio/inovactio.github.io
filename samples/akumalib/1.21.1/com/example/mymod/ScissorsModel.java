package com.example.mymod;

import com.inovactio.akumalib.client.firstperson.ArmCoating;
import com.inovactio.akumalib.client.firstperson.HandGraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import javax.annotation.Nullable;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityOverlay;
import xyz.pixelatedw.mineminenomi.api.morph.HumanoidMorphModel;

public abstract class ScissorsModel<T extends LivingEntity> extends HumanoidMorphModel<T> implements HandGraft {

    private final ModelPart blades;

    public ScissorsModel(ModelPart root) {
        super(root);
        this.blades = root.getChild("blades");
    }

    // --8<-- [start:graft]
    @Override
    public void renderGraftOn(
            LivingEntity entity, ModelPart playerArm, HumanoidArm side, PoseStack stack,
            MultiBufferSource buffers, int light, @Nullable AbilityOverlay coating) {
        this.blades.copyFrom(playerArm);    // where the game has just drawn the arm
        VertexConsumer buffer =
                buffers.getBuffer(RenderType.entityCutoutNoCull(MyLooks.SCISSORS));
        this.blades.render(stack, buffer, light, OverlayTexture.NO_OVERLAY);
        if (coating != null) {              // Haki on the arm: on the blades too
            ArmCoating.coat(this.blades, coating, stack, buffers, light);
        }
    }
    // --8<-- [end:graft]
}
