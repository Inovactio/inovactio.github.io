package com.example.mymod;

import com.inovactio.akumalib.api.abilities.IChargeInterruptible;
import com.inovactio.akumalib.api.abilities.components.ChargeGuard;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import xyz.pixelatedw.mineminenomi.api.abilities.Ability;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.abilities.IAbility;
import xyz.pixelatedw.mineminenomi.api.abilities.components.AnimationComponent;
import xyz.pixelatedw.mineminenomi.api.abilities.components.ChargeComponent;
import xyz.pixelatedw.mineminenomi.init.ModEffects;

public class ChargedBlowAbility extends Ability implements IChargeInterruptible {

    private static final float COOLDOWN = 200.0F;
    private static final int CHARGE = 40;

    private final AnimationComponent animationComponent = new AnimationComponent(this);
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
        // the charge went to its end: strike
        this.cooldownComponent.startCooldown(user, COOLDOWN);
    }
    // --8<-- [end:guard]

    public ChargedBlowAbility(AbilityCore<ChargedBlowAbility> core) {
        super(core);
        this.addComponents(this.chargeComponent, this.animationComponent);
        this.addUseEvent((user, ability) -> this.chargeComponent.startCharging(user, CHARGE));
    }

    // --8<-- [start:interrupt]
    private void onChargeStart(LivingEntity user, IAbility ability) {
        user.addEffect(new MobEffectInstance(ModEffects.MOVEMENT_BLOCKED.get(), CHARGE,
                1, false, false));
    }

    /** From IChargeInterruptible: takes back what the start of the charge did. */
    @Override
    public void onChargeInterrupted(LivingEntity user) {
        user.removeEffect(ModEffects.MOVEMENT_BLOCKED.get());
        float cooldown = this.chargeGuard.partialCooldown(COOLDOWN);
        this.cooldownComponent.startCooldown(user, cooldown);
    }
    // --8<-- [end:interrupt]
}
