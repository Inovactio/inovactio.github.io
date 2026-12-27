package com.example.mymod;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.material.EmptyFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.registries.RegistryObject;

public class RegistryExamples {

    // --8<-- [start:main]
    // the id is the name: knock_up
    public static final RegistryObject<SoundEvent> KNOCK_UP =
            MyContent.REGISTRY.registerSound("Knock Up");

    // the id is given: a name in capitals or in another alphabet
    public static final RegistryObject<SaltedEffect> SALTED =
            MyContent.REGISTRY.registerEffect("Très salé", "salted", SaltedEffect::new);
    // --8<-- [end:main]

    // --8<-- [start:own]
    // no method for a fluid or a structure: on the register itself
    public static final RegistryObject<Fluid> BROTH =
            MyContent.REGISTRY.FLUIDS.register("broth", EmptyFluid::new);
    // --8<-- [end:own]
}
