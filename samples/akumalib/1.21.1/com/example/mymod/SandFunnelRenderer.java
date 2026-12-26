package com.example.mymod;

import com.inovactio.akumalib.client.models.TornadoModel;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;

/** On the client only. */
public class SandFunnelRenderer extends EntityRenderer<SandFunnel> {

    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath("mymod", "textures/entity/sand_funnel.png");
    private final TornadoModel<SandFunnel> model;

    public SandFunnelRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new TornadoModel<>(context.bakeLayer(TornadoModel.LAYER_LOCATION));
    }

    // --8<-- [start:render]
    @Override
    public void render(SandFunnel funnel, float yaw, float partialTick, PoseStack pose,
            MultiBufferSource buffers, int light) {
        float wide = funnel.getSize() * 16.0F / TornadoModel.WIDTH_PX;
        float tall = funnel.getSize() * 16.0F / TornadoModel.HEIGHT_PX;
        pose.pushPose();
        pose.scale(-wide, -tall, wide);
        // the ground of the model is 24 pixels down, and its middle is off to one side
        pose.translate(-TornadoModel.AXIS_PX / 16.0F, -1.5F, -TornadoModel.AXIS_PX / 16.0F);
        this.model.setupAnim(funnel, 0.0F, 0.0F, funnel.tickCount + partialTick, 0.0F, 0.0F);
        this.model.renderToBuffer(
                pose, buffers.getBuffer(RenderType.entityTranslucent(TEXTURE)),
                light, OverlayTexture.NO_OVERLAY, 0x99FFFFFF);
        pose.popPose();
    }

    /** Its box is small on the client: without this, it vanishes when its foot is off the screen. */
    @Override
    public boolean shouldRender(SandFunnel funnel, Frustum view, double x, double y, double z) {
        return true;
    }
    // --8<-- [end:render]

    @Override
    public ResourceLocation getTextureLocation(SandFunnel funnel) {
        return TEXTURE;
    }
}
