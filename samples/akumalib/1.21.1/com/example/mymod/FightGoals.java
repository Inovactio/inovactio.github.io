package com.example.mymod;

import com.inovactio.akumalib.api.entities.ai.HitAndRunGoal;
import com.inovactio.akumalib.api.entities.ai.NpcAbilityGoals;
import com.inovactio.akumalib.api.morph.FormHold;
import com.inovactio.akumalib.util.HeldMelee;
import com.inovactio.akumalib.util.Techniques;
import net.minecraft.world.entity.Mob;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;

public class FightGoals {

    static AbilityCore.Builder<PetrifyAbility> goals(AbilityCore.Builder<PetrifyAbility> builder) {
        // --8<-- [start:away]
        return builder.addGoalWrapper((mob, core) -> {
            HitAndRunGoal.give(mob, walker -> new HitAndRunGoal(walker, MySupport::hasFruit)
                    .setStay(60)       // it fights for 3 seconds
                    .setFar(9.0D));    // then goes 9 blocks away
            return new NpcAbilityGoals.CloseMelee<>(mob, core);
        });
        // --8<-- [end:away]
    }

    static void hold() {
        // --8<-- [start:held]
        // once, in the common setup: no punch while this technique runs
        HeldMelee.whilst(mob -> Techniques.isRunning(mob, MyAbilities.CLAW_STRIKE.get()));
        // --8<-- [end:held]
    }

    static void forms() {
        // --8<-- [start:form]
        // once, in the common setup: 30 seconds at least, 40 once the fruit is awakened
        FormHold.declare(MyPoints.BEAST, FormHold.HEART, FormHold.HEART_LONG);
        // --8<-- [end:form]
    }

    static boolean leaves(Mob mob, boolean usable) {
        // --8<-- [start:leave]
        // in the goal that takes the form off
        return FormHold.mayLeave(mob, MyPoints.BEAST.get(), usable);
        // --8<-- [end:leave]
    }
}
