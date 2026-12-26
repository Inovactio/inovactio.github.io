package com.example.mymod;

import xyz.pixelatedw.mineminenomi.api.abilities.Ability;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.abilities.components.AnimationComponent;
import xyz.pixelatedw.mineminenomi.init.ModAnimations;

public class PointAbility extends Ability {

    // --8<-- [start:play]
    private final AnimationComponent animation = new AnimationComponent(this);

    public PointAbility(AbilityCore<PointAbility> core) {
        super(core);
        this.addComponents(this.animation);
        this.addUseEvent((user, ability) ->
                // half a second
                this.animation.start(user, ModAnimations.POINT_RIGHT_ARM, 10));
    }
    // --8<-- [end:play]
}
