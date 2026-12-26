package com.example.mymod;

import com.inovactio.akumalib.api.abilities.HeldKey;
import net.minecraft.world.entity.LivingEntity;
import xyz.pixelatedw.mineminenomi.api.abilities.Ability;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.abilities.IAbility;
import xyz.pixelatedw.mineminenomi.api.abilities.components.ChargeComponent;

// --8<-- [start:main]
public class DrawBowAbility extends Ability implements HeldKey {

    private final ChargeComponent chargeComponent = new ChargeComponent(this, true)
            .addEndEvent(this::onRelease);

    public DrawBowAbility(AbilityCore<DrawBowAbility> core) {
        super(core);
        this.addComponents(this.chargeComponent);
        this.addUseEvent(this::onUse);
    }

    /** The key down, then the key up: AkumaLib presses once more for you. */
    private void onUse(LivingEntity user, IAbility ability) {
        if (this.chargeComponent.isCharging()) {
            this.chargeComponent.stopCharging(user);
        } else {
            this.chargeComponent.startCharging(user, 40.0F);
        }
    }

    /** From HeldKey: does it go on only while the key is down? */
    @Override
    public boolean isHeldByKey() {
        return this.chargeComponent.isCharging();
    }

    private void onRelease(LivingEntity user, IAbility ability) {
        // shoot, by this.chargeComponent.getChargePercentage()
        this.cooldownComponent.startCooldown(user, 60.0F);
    }
}
// --8<-- [end:main]
