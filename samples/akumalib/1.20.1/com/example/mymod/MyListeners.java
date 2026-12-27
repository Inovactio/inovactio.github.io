package com.example.mymod;

import com.example.mymod.CreatureEvents;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;

public class MyListeners {

    // --8<-- [start:main]
    /** Called from your mod's constructor: MyListeners.register(modEventBus). */
    static void register(IEventBus modEventBus) {
        // "your listeners, on the mod's bus": what happens while the game starts
        modEventBus.addListener(EntityEvents::attributes);
        // "common setup": once, on both sides, when everything is registered
        modEventBus.addListener((FMLCommonSetupEvent event) ->
                event.enqueueWork(MyRaces::setup));
        // "your listener, on the game's bus": what happens while people play
        MinecraftForge.EVENT_BUS.addListener(CreatureEvents::captured);
    }
    // --8<-- [end:main]
}
