package com.example.mymod;

import com.inovactio.akumalib.api.entities.ai.NpcAbilityGoals;
import com.inovactio.akumalib.util.NpcStyles;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.phys.Vec3;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;

public class NpcFruitExamples {

    static AbilityCore.Builder<PetrifyAbility> goal(AbilityCore.Builder<PetrifyAbility> builder) {
        // --8<-- [start:goal]
        // where you build the ability: an NPC uses it within 4 blocks of its target
        return builder.addGoalWrapper((mob, core) ->
                new NpcAbilityGoals.CloseMelee<>(mob, core).setActivationDistance(4.0F));
        // --8<-- [end:goal]
    }

    static void give(Mob mob) {
        // --8<-- [start:give]
        NpcStyles.giveFruit(mob, MyContent.MY_MY_NO_MI.get());
        NpcStyles.takeFruit(mob);
        // --8<-- [end:give]
    }

    static void aim(LivingEntity user, AbilityCore<?> core) {
        // --8<-- [start:aim]
        // a player: the enemy they look at. An NPC: its target, if it sees it. `null`: nobody
        LivingEntity target = NpcAbilityGoals.inSight(user, 6.0F, core);
        Vec3 point = NpcAbilityGoals.aimPoint(user, 32.0D);
        // --8<-- [end:aim]
    }
}
