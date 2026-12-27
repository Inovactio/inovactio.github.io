package com.example.mymod;

import net.neoforged.bus.api.IEventBus;

public class EntityMod {

    static void register(IEventBus modEventBus) {
        // --8<-- [start:main]
        MyEntities.init();
        MyContent.REGISTRY.ENTITY_TYPES.register(modEventBus);
        // --8<-- [end:main]
    }
}
