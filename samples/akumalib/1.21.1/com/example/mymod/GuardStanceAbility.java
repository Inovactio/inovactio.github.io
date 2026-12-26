package com.example.mymod;

import net.minecraft.world.entity.LivingEntity;
import xyz.pixelatedw.mineminenomi.api.abilities.Ability;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.abilities.components.AnimationComponent;
import xyz.pixelatedw.mineminenomi.api.abilities.components.ContinuousComponent;
import xyz.pixelatedw.mineminenomi.init.ModAnimations;

public class GuardStanceAbility extends Ability {

    private final AnimationComponent animation = new AnimationComponent(this);
    // --8<-- [start:hold]
    private final ContinuousComponent continuous = new ContinuousComponent(this, true)
            .addStartEvent((user, ability) -> this.start(user))
            // or it plays for ever
            .addEndEvent((user, ability) -> this.animation.stop(user));

    private void start(LivingEntity user) {
        this.animation.start(user, ModAnimations.CROSSED_ARMS);
    }
    // --8<-- [end:hold]

    public GuardStanceAbility(AbilityCore<GuardStanceAbility> core) {
        super(core);
        this.addComponents(this.animation, this.continuous);
        this.addUseEvent((user, ability) -> this.continuous.triggerContinuity(user));
    }
}
