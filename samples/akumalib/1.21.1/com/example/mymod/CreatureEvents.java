package com.example.mymod;

import com.inovactio.akumalib.api.entities.creatures.CatchableCreature;
import com.inovactio.akumalib.api.entities.creatures.CreatureCaptureEvent;
import com.inovactio.akumalib.api.entities.creatures.CreaturePerch;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;

public class CreatureEvents {

    // --8<-- [start:bus]
    /** Your listeners, on the mod's bus. */
    static void attributes(EntityAttributeCreationEvent event) {
        event.put(
                MyCreatures.HERCULES_BEETLE.get(), HerculesBeetle.createAttributes().build());
    }

    static void placement(RegisterSpawnPlacementsEvent event) {
        event.register(MyCreatures.HERCULES_BEETLE.get(),
                SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                // on the ground, with a trunk less than 8 blocks away
                (type, level, reason, pos, random) ->
                        Mob.checkMobSpawnRules(type, level, reason, pos, random)
                                && CreaturePerch.onSide(BlockTags.LOGS).isNear(level, pos, 8),
                RegisterSpawnPlacementsEvent.Operation.REPLACE);
    }
    // --8<-- [end:bus]

    // --8<-- [start:captured]
    /** Your listener, on the game's bus. */
    static void captured(CreatureCaptureEvent event) {
        if (event.getCreature().getVariant() == 1) {
            event.getLoot().add(new ItemStack(Items.GOLD_NUGGET));
        }
    }
    // --8<-- [end:captured]

    static void quiet() {
        // --8<-- [start:quiet]
        // once, in your mod's constructor: such a player comes 2 blocks closer
        CatchableCreature.addQuietStep(player -> MySupport.hasFruit(player) ? 2.0D : 0.0D);
        // and has a second more before it flies away
        CatchableCreature.addLinger(player -> MySupport.hasFruit(player) ? 20 : 0);
        // --8<-- [end:quiet]
    }

    static void release(ServerLevel level, Vec3 at, Player player) {
        // --8<-- [start:release]
        // the last number is its variant
        CatchableCreature.release(
                MyCreatures.HERCULES_BEETLE.get(), level, at, player.getYRot(), 0);
        // --8<-- [end:release]
    }
}
