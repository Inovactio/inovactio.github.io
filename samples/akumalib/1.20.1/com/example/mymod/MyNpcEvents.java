package com.example.mymod;

import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
import xyz.pixelatedw.mineminenomi.entities.mobs.OPEntity;

public class MyNpcEvents {

    // --8<-- [start:main]
    /** Its health and its speed. */
    static void attributes(EntityAttributeCreationEvent event) {
        event.put(MyNpcs.SENTRY.get(), Sentry.createAttributes().build());
    }

    /** Where it may appear by itself: on the ground, under the sky, by day. */
    static void placement(SpawnPlacementRegisterEvent event) {
        event.register(MyNpcs.SENTRY.get(),
                SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                OPEntity::checkSpawnRules,
                SpawnPlacementRegisterEvent.Operation.REPLACE);
    }
    // --8<-- [end:main]
}
