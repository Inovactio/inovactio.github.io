package com.example.mymod;

import com.inovactio.akumalib.api.abilities.IChargeInterruptible;
import com.inovactio.akumalib.api.abilities.components.ChargeGuard;
import com.inovactio.akumalib.api.entities.ai.NpcAbilityGoals;
import com.inovactio.akumalib.util.AkumaAbilityHelper;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.registries.DeferredHolder;
import xyz.pixelatedw.mineminenomi.api.abilities.Ability;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCategory;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityDescriptionLine;
import xyz.pixelatedw.mineminenomi.api.abilities.IAbility;
import xyz.pixelatedw.mineminenomi.api.abilities.components.AnimationComponent;
import xyz.pixelatedw.mineminenomi.api.abilities.components.ChargeComponent;
import xyz.pixelatedw.mineminenomi.api.abilities.components.CooldownComponent;
import xyz.pixelatedw.mineminenomi.api.abilities.components.DealDamageComponent;
import xyz.pixelatedw.mineminenomi.init.ModAnimations;
import xyz.pixelatedw.mineminenomi.init.ModEffects;

public class ChargedBlowAbility extends Ability implements IChargeInterruptible {

    private static final float DAMAGE = 12.0F;     // health points
    private static final float REACH = 4.0F;       // blocks
    private static final int CHARGE = 40;          // ticks: 20 = 1 second
    private static final float COOLDOWN = 200.0F;  // ticks

    public static final DeferredHolder<AbilityCore<?>, AbilityCore<ChargedBlowAbility>>
            INSTANCE = MyContent.REGISTRY.registerAbility(
                    "charged_blow", "Charged Blow", (id, name) ->
                    new AbilityCore.Builder<>(id, name, AbilityCategory.DEVIL_FRUITS,
                            ChargedBlowAbility::new)
                            .addAdvancedDescriptionLine(AbilityDescriptionLine.NEW_LINE,
                                    CooldownComponent.getTooltip(COOLDOWN),
                                    ChargeComponent.getTooltip(CHARGE),
                                    DealDamageComponent.getTooltip(
                                            AkumaAbilityHelper.scaledDamage(DAMAGE)))
                            // for an NPC: it uses it within 3 blocks of its target
                            .addGoalWrapper((mob, core) ->
                                    new NpcAbilityGoals.CloseMelee<>(mob, core)
                                            .setActivationDistance(3.0F))
                            .build("mymod"));

    private final AnimationComponent animationComponent = new AnimationComponent(this);
    private final DealDamageComponent dealDamageComponent = new DealDamageComponent(this);
    // --8<-- [start:guard]
    private final ChargeComponent chargeComponent = new ChargeComponent(this)
            .addStartEvent(this::onChargeStart)
            .addEndEvent(this::onChargeEnd);
    private final ChargeGuard chargeGuard = new ChargeGuard(this.chargeComponent);

    private void onChargeEnd(LivingEntity user, IAbility ability) {
        this.animationComponent.stop(user);    // whatever ended the charge
        if (!this.chargeGuard.completed()) {
            float cooldown = this.chargeGuard.partialCooldown(COOLDOWN);
            this.cooldownComponent.startCooldown(user, cooldown);
            return;
        }
        // the charge went to its end: strike the enemy in front
        LivingEntity target = NpcAbilityGoals.inSight(user, REACH, this.getCore());
        if (target != null) {
            AkumaAbilityHelper.hurtBurst(this.dealDamageComponent, user, target,
                    AkumaAbilityHelper.scaledDamage(DAMAGE));
        }
        this.cooldownComponent.startCooldown(user, COOLDOWN);
    }
    // --8<-- [end:guard]

    public ChargedBlowAbility(AbilityCore<ChargedBlowAbility> core) {
        super(core);
        // each component you declare. Only cooldownComponent is there already
        this.addComponents(
                this.chargeComponent, this.animationComponent, this.dealDamageComponent);
        // the press. A second one does nothing.
        // With new ChargeComponent(this, true), it would stop the charge
        this.addUseEvent((user, ability) ->
                this.chargeComponent.startCharging(user, CHARGE));
    }

    // --8<-- [start:interrupt]
    private void onChargeStart(LivingEntity user, IAbility ability) {
        this.animationComponent.start(user, ModAnimations.CHARGE_PUNCH);
        user.addEffect(new MobEffectInstance(ModEffects.MOVEMENT_BLOCKED, CHARGE,
                1, false, false));
    }

    /** From IChargeInterruptible: takes back what the start of the charge did. */
    @Override
    public void onChargeInterrupted(LivingEntity user) {
        this.animationComponent.stop(user);
        user.removeEffect(ModEffects.MOVEMENT_BLOCKED);
        float cooldown = this.chargeGuard.partialCooldown(COOLDOWN);
        this.cooldownComponent.startCooldown(user, cooldown);
    }
    // --8<-- [end:interrupt]
}
