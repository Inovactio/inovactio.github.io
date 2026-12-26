package com.example.mymod;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(MyMod.MODID)
public class MyMod {

    public static final String MODID = "mymod";

    public MyMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        MyContent.init();
        MyContent.REGISTRY.ABILITIES.register(modEventBus);
        MyContent.REGISTRY.ITEMS.register(modEventBus);
    }
}
