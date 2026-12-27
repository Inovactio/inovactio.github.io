package com.example.mymod;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import xyz.pixelatedw.mineminenomi.renderers.entities.mobs.OPHumanoidRenderer;

public class MyNpcClient {

    // --8<-- [start:main]
    static void renderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(MyNpcs.SENTRY.get(), context ->
                new OPHumanoidRenderer.Factory<Sentry>(context).create(context));
    }
    // --8<-- [end:main]
}
