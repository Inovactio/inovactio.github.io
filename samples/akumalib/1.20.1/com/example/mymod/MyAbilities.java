package com.example.mymod;

import net.minecraftforge.registries.RegistryObject;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;

// --8<-- [start:main]
public class MyAbilities {

    public static final RegistryObject<AbilityCore<GroundSlamAbility>> CLAW_STRIKE = GroundSlamAbility.INSTANCE;
    public static final RegistryObject<AbilityCore<GroundSlamAbility>> CLAW_FLURRY = GroundSlamAbility.INSTANCE;
    public static RegistryObject<AbilityCore<PetrifyAbility>> PETRIFY;
}
// --8<-- [end:main]
