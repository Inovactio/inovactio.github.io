package com.example.mymod;

import com.inovactio.akumalib.api.abilities.GrabAbility;
import com.inovactio.akumalib.util.AkumaAbilityHelper;
import net.minecraft.world.entity.LivingEntity;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.util.Interval;

// --8<-- [start:main]
public class ChokeAbility extends GrabAbility {

    private final Interval squeeze = new Interval(20);

    public ChokeAbility(AbilityCore<ChokeAbility> core) {
        // 20 ticks to catch someone, held for 60, cooldown 200, held 2 blocks away
        super(core, 20.0F, 60.0F, 200.0F, 2.0F);
    }

    /** Each tick of the hold: once a second here. */
    @Override
    protected void onHoldTick(LivingEntity user, LivingEntity target) {
        if (this.squeeze.canTick()) {
            this.dealDamageComponent.hurtTarget(user, target,
                    AkumaAbilityHelper.scaledDamage(1.0F));
        }
    }

    /** The end. `completed` is false when the user let go early. */
    @Override
    protected void onRelease(LivingEntity user, LivingEntity target, boolean completed) {
        if (completed) {
            AkumaAbilityHelper.hurtBurst(this.dealDamageComponent, user, target,
                    AkumaAbilityHelper.scaledDamage(6.0F));
        }
    }
}
// --8<-- [end:main]
