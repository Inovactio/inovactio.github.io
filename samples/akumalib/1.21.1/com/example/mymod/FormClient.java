package com.example.mymod;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import xyz.pixelatedw.mineminenomi.api.morph.MorphInfo;
import xyz.pixelatedw.mineminenomi.init.ModMorphs;
import xyz.pixelatedw.mineminenomi.renderers.morphs.MorphRenderer;

/** On the client only. */
public class FormClient {

    // --8<-- [start:models]
    /** Your listener of this event, on the mod's bus. */
    static void addLayers(EntityRenderersEvent.AddLayers event) {
        EntityRendererProvider.Context context = event.getContext();

        // a full form: a renderer that draws it instead of the player
        MorphInfo beast = MyMorphs.BEAST.get();
        ModMorphs.Client.MORPH_RENDERERS.put(beast, new MorphRenderer<>(context, beast,
                new BeastModel<LivingEntity>(context.bakeLayer(BeastModel.LAYER))));

        // a hybrid: a model, drawn over the player
        ModMorphs.Client.PARTIAL_MORPHS_RENDERERS.put(MyMorphs.HYBRID.get(),
                new BeastModel<LivingEntity>(context.bakeLayer(BeastModel.LAYER)));
    }
    // --8<-- [end:models]
}
