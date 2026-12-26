package com.example.mymod;

import com.inovactio.akumalib.api.abilities.IBladedHandsAbility;
import net.minecraft.world.entity.LivingEntity;
import xyz.pixelatedw.mineminenomi.api.abilities.Ability;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.abilities.components.ContinuousComponent;

// --8<-- [start:main]
public class ClawsAbility extends Ability implements IBladedHandsAbility {

    private final ContinuousComponent continuousComponent =
            new ContinuousComponent(this, true);

    public ClawsAbility(AbilityCore<ClawsAbility> core) {
        super(core);
        this.addComponents(this.continuousComponent);
        this.addUseEvent((user, ability) -> this.continuousComponent.triggerContinuity(user));
    }

    /** While true, bare hands count as a sword. */
    @Override
    public boolean hasBladedHands(LivingEntity entity) {
        return this.continuousComponent.isContinuous();
    }
}
// --8<-- [end:main]
