package com.example.mymod;

import net.neoforged.neoforge.registries.DeferredHolder;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;

// --8<-- [start:main]
public class MyAbilities {

    public static final DeferredHolder<AbilityCore<?>, AbilityCore<GroundSlamAbility>> CLAW_STRIKE = GroundSlamAbility.INSTANCE;
    public static final DeferredHolder<AbilityCore<?>, AbilityCore<GroundSlamAbility>> CLAW_FLURRY = GroundSlamAbility.INSTANCE;
    public static DeferredHolder<AbilityCore<?>, AbilityCore<PetrifyAbility>> PETRIFY;
}
// --8<-- [end:main]
