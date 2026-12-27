package com.example.mymod;

import com.inovactio.akumalib.api.renderers.LatchingProjectileRenderer;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import xyz.pixelatedw.mineminenomi.api.entities.NuProjectileRenderer;

/** Your listeners, on the mod's bus, on the client only. */
public class EntityClient {

    // --8<-- [start:main]
    static void renderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(MyEntities.BONE.get(),
                new NuProjectileRenderer.Factory<BoneProjectile>()
                        .setModel(context ->
                                new BoneModel<>(context.bakeLayer(BoneModel.LAYER)))
                        .setTexture(ResourceLocation.fromNamespaceAndPath(
                                "mymod", "textures/entity/bone.png")));
    }

    static void models(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(BoneModel.LAYER, BoneModel::createBodyLayer);
    }
    // --8<-- [end:main]

    static void others(EntityRenderersEvent.RegisterRenderers event) {
        // --8<-- [start:blade]
        event.registerEntityRenderer(MyEntities.BLADE.get(),
                LatchingProjectileRenderer.hidingWhenLatched(
                        new NuProjectileRenderer.Factory<BladeProjectile>()
                                .setModel(context ->
                                        new BoneModel<>(context.bakeLayer(BoneModel.LAYER)))
                                .setTexture(ResourceLocation.fromNamespaceAndPath(
                                        "mymod", "textures/entity/blade.png"))));
        // --8<-- [end:blade]
        event.registerEntityRenderer(MyEntities.SAND_FUNNEL.get(), SandFunnelRenderer::new);
        event.registerEntityRenderer(MyEntities.SPORE_COPY.get(), SporeCopyRenderer::new);
    }
}
