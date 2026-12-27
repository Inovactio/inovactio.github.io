package com.example.mymod;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

// --8<-- [start:main]
/** "On the client": found by itself, and never loaded by a server. */
@EventBusSubscriber(modid = "mymod",
        bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class MyClientListeners {

    @SubscribeEvent
    public static void renderers(EntityRenderersEvent.RegisterRenderers event) {
        EntityClient.renderers(event);
    }

    @SubscribeEvent
    public static void setup(FMLClientSetupEvent event) {
        event.enqueueWork(CreatorExamples::force);
    }
}
// --8<-- [end:main]
