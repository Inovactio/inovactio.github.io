package com.example.mymod;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

// --8<-- [start:main]
/** "On the client": found by itself, and never loaded by a server. */
@Mod.EventBusSubscriber(modid = "mymod",
        bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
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
