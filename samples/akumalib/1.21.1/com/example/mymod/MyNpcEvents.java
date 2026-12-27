package com.example.mymod;

import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import xyz.pixelatedw.mineminenomi.entities.mobs.OPEntity;

public class MyNpcEvents {

    // --8<-- [start:main]
    /** Its health and its speed. */
    static void attributes(EntityAttributeCreationEvent event) {
        event.put(MyNpcs.SENTRY.get(), Sentry.createAttributes().build());
    }

    /** Where it may appear by itself: on the ground, under the sky, by day. */
    static void placement(RegisterSpawnPlacementsEvent event) {
        event.register(MyNpcs.SENTRY.get(),
                SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                OPEntity::checkSpawnRules,
                RegisterSpawnPlacementsEvent.Operation.REPLACE);
    }
    // --8<-- [end:main]
}
