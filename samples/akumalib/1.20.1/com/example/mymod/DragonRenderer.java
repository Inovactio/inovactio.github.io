package com.example.mymod;

import com.inovactio.akumalib.client.models.DragonThirteenModel;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Mob;

/** On the client only. */
public class DragonRenderer extends EntityRenderer<Mob> {

    // --8<-- [start:main]
    private final DragonThirteenModel<Mob> model;

    public DragonRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new DragonThirteenModel<>(
                context.bakeLayer(DragonThirteenModel.LAYER_LOCATION));
    }

    @Override
    public void render(Mob dragon, float yaw, float partialTick, PoseStack pose,
            MultiBufferSource buffers, int light) {
        // as tall as the box of the entity
        float scale = dragon.getBbHeight() * 16.0F / DragonThirteenModel.HEIGHT_PX;
        pose.pushPose();
        pose.mulPose(Axis.YP.rotationDegrees(180.0F - dragon.getYRot()));
        pose.scale(-scale, -scale, scale);
        pose.translate(0.0F, -1.501F, 0.0F);
        // its age, how much it roars, how much it strikes: from 0 to 1
        this.model.animate(dragon.tickCount + partialTick, 0.0F, 0.0F);
        this.model.renderToBuffer(pose,
                buffers.getBuffer(RenderType.entityTranslucent(DragonThirteenModel.TEXTURE)),
                light, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
        pose.popPose();
    }
    // --8<-- [end:main]

    @Override
    public ResourceLocation getTextureLocation(Mob dragon) {
        return DragonThirteenModel.TEXTURE;
    }
}
