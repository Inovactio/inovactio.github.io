package com.example.mymod;

import com.inovactio.akumalib.api.factions.FactionRules;
import com.inovactio.akumalib.util.AkumaAbilityHelper;
import com.inovactio.akumalib.util.AkumaAim;
import com.inovactio.akumalib.util.AkumaTargeting;
import com.inovactio.akumalib.util.Masters;
import com.inovactio.akumalib.util.Quarry;
import java.util.UUID;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.phys.Vec3;
import xyz.pixelatedw.mineminenomi.api.abilities.Ability;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.abilities.IAbility;
import xyz.pixelatedw.mineminenomi.api.abilities.components.DealDamageComponent;
import xyz.pixelatedw.mineminenomi.api.abilities.components.RangeComponent;

/** The code of the targeting pages, compiled as it is shown. */
public class TargetingExamples extends Ability {

    private static final float DAMAGE = 8.0F;
    private static final float COOLDOWN = 100.0F;

    private final RangeComponent rangeComponent = new RangeComponent(this);
    private final DealDamageComponent dealDamageComponent = new DealDamageComponent(this);

    public TargetingExamples(AbilityCore<TargetingExamples> core) {
        super(core);
        this.addComponents(this.rangeComponent, this.dealDamageComponent);
        this.addUseEvent(this::onUseEvent);
    }

    // --8<-- [start:minimal]
    private void onUseEvent(LivingEntity user, IAbility ability) {
        LivingEntity target = AkumaAim.inSight(user, 12.0F, this.getCore());
        if (target == null) {
            this.cooldownComponent.startCooldown(user,
                    AkumaAbilityHelper.FAILED_PRESS_COOLDOWN);
            return;
        }
        AkumaAbilityHelper.hurtBurst(this.dealDamageComponent, user, target,
                AkumaAbilityHelper.scaledDamage(DAMAGE));
        this.cooldownComponent.startCooldown(user, COOLDOWN);
    }
    // --8<-- [end:minimal]

    private void line(LivingEntity user) {
        // --8<-- [start:line]
        // 8 blocks long, 1.2 wide: a wider line forgives a small error of aim
        AkumaTargeting.firstInLine(this.rangeComponent, user, 8.0F, 1.2F)
                .ifPresent(target -> {
                    // ...
                });
        // --8<-- [end:line]
    }

    private void cone(LivingEntity user) {
        // --8<-- [start:cone]
        for (LivingEntity target : AkumaAim.around(user, 6.0, this.getCore())) {
            if (AkumaTargeting.inCone(user, target, 45.0F)) {
                // ...
            }
        }
        // --8<-- [end:cone]
    }

    private void point(LivingEntity user) {
        // --8<-- [start:point]
        Vec3 impact = AkumaTargeting.aimPoint(user, 40.0);
        // --8<-- [end:point]
    }

    private void filter(LivingEntity user) {
        // --8<-- [start:filter]
        LivingEntity target = AkumaTargeting.firstInSight(user, 12.0F, body -> !body.isPassenger());
        // --8<-- [end:filter]
    }

    private void hide(LivingEntity user) {
        // --8<-- [start:hide]
        Quarry.dropPursuers(user, 32.0);
        // --8<-- [end:hide]
    }

    static class MyGuards {
        static boolean fighting(LivingEntity a, LivingEntity b) { return false; }
        static boolean spares(LivingEntity a, LivingEntity b) { return false; }
    }

    static class MyLeash {
        static UUID holderOf(Mob mob) { return null; }
    }

    static void rules() {
        // --8<-- [start:rules]
        FactionRules.register(ResourceLocation.fromNamespaceAndPath("mymod", "guards"),
                (attacker, target) -> {
            if (MyGuards.fighting(attacker, target)) return true; // enemies
            if (MyGuards.spares(attacker, target)) return false;  // friends
            return null;                                          // no say
        });
        // --8<-- [end:rules]
    }

    static void claim() {
        // --8<-- [start:claim]
        Masters.claim(ResourceLocation.fromNamespaceAndPath("mymod", "leash"),
                mob -> MyLeash.holderOf(mob)); // the master's UUID, or null
        // --8<-- [end:claim]
    }

    static void masters(Mob mob, LivingEntity user) {
        // --8<-- [start:taken]
        if (Masters.isTaken(mob, user)) {
            return;    // somebody else's
        }
        // --8<-- [end:taken]
    }
}
