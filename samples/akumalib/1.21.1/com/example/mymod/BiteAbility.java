package com.example.mymod;

import xyz.pixelatedw.mineminenomi.api.abilities.Ability;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;

public class BiteAbility extends Ability {

    // --8<-- [start:gate]
    public BiteAbility(AbilityCore<BiteAbility> core) {
        super(core);
        this.addCanUseCheck(MyGates.IN_BEAST);
        // stops it when the user leaves the form
        this.addContinueUseCheck(MyGates.IN_BEAST);
    }
    // --8<-- [end:gate]
}
