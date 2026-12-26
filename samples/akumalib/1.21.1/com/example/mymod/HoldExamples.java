package com.example.mymod;

import com.inovactio.akumalib.api.common.HoldBudget;
import com.inovactio.akumalib.api.common.Pins;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;

public class HoldExamples {

    static void slow(LivingEntity target) { }
    static void letGo(LivingEntity target) { }

    static void budget(LivingEntity user, LivingEntity target) {
        // --8<-- [start:budget]
        HoldBudget.Rules rules = HoldBudget.Rules.DEFAULT;    // 2 s for a player, 4 for a creature
        HoldBudget.Hold hold = HoldBudget.hold(user, target, rules, 40, why -> letGo(target));
        if (hold == null) {
            return;    // held long enough already, or too big: hit it, do not hold it
        }
        // ... and when your ability ends early:
        hold.release();
        // --8<-- [end:budget]
    }

    // --8<-- [start:rules]
    /** 4 seconds at most, and no user of this fruit pins the same body again for 8. */
    static final HoldBudget.Rules PIN = HoldBudget.Rules.DEFAULT
            .withTicks(80, 80).withLink(0).withRespite(0).withMaxSize(Float.MAX_VALUE)
            .withSharedRespite(ResourceLocation.fromNamespaceAndPath("mymod", "glare"), 160);
    // --8<-- [end:rules]

    static void pin(LivingEntity user, LivingEntity target) {
        // --8<-- [start:pin]
        // for as long as their doriki allows, or until the target strikes the user
        HoldBudget.Hold pin = Pins.pinUntilStruck(user, target, PIN, Pins.ticks(user, target), why -> {
            // the target is free again
        });
        // --8<-- [end:pin]
    }
}
