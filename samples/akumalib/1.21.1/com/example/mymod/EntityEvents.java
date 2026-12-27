package com.example.mymod;

import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;

/** Your listeners, on the mod's bus. */
public class EntityEvents {

    // --8<-- [start:attributes]
    static void attributes(EntityAttributeCreationEvent event) {
        event.put(MyEntities.SPORE_COPY.get(), SporeCopy.createAttributes().build());
    }
    // --8<-- [end:attributes]
}
