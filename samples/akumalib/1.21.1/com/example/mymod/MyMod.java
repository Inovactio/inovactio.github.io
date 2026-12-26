package com.example.mymod;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(MyMod.MODID)
public class MyMod {

    public static final String MODID = "mymod";

    public MyMod(IEventBus modEventBus, ModContainer container) {
        MyContent.init();
        MyContent.REGISTRY.ABILITIES.register(modEventBus);
        MyContent.REGISTRY.ITEMS.register(modEventBus);
    }
}
