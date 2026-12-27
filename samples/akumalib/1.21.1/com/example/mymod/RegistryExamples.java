package com.example.mymod;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.level.material.EmptyFluid;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.registries.DeferredHolder;

public class RegistryExamples {

    // --8<-- [start:main]
    // the id is the name: knock_up
    public static final DeferredHolder<SoundEvent, SoundEvent> KNOCK_UP =
            MyContent.REGISTRY.registerSound("Knock Up");

    // the id is given: a name in capitals or in another alphabet
    public static final DeferredHolder<MobEffect, SaltedEffect> SALTED =
            MyContent.REGISTRY.registerEffect("Très salé", "salted", SaltedEffect::new);
    // --8<-- [end:main]

    // --8<-- [start:own]
    // no method for a fluid or a structure: on the register itself
    public static final DeferredHolder<Fluid, Fluid> BROTH =
            MyContent.REGISTRY.FLUIDS.register("broth", EmptyFluid::new);
    // --8<-- [end:own]
}
