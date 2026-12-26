package com.example.mymod;

import com.inovactio.akumalib.api.renderers.CatchableCreatureRenderer;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

/** On the client only. */
public class CreatureClient {

    // --8<-- [start:main]
    static void renderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(MyCreatures.HERCULES_BEETLE.get(),
                context -> new CatchableCreatureRenderer<>(context,
                        new BoneModel<>(context.bakeLayer(BoneModel.LAYER)), 0.2F,
                        // one texture for each variant
                        texture("hercules"), texture("golden")));
    }

    private static ResourceLocation texture(String name) {
        return ResourceLocation.fromNamespaceAndPath(
                "mymod", "textures/entity/" + name + ".png");
    }
    // --8<-- [end:main]
}
