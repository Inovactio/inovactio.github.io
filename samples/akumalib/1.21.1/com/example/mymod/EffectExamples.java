package com.example.mymod;

import com.inovactio.akumalib.api.effects.AkumaEffectGroups;
import com.inovactio.akumalib.api.effects.AkumaReactions;
import com.inovactio.akumalib.api.effects.AkumaStates;
import com.inovactio.akumalib.api.effects.SatietyEffect;
import com.inovactio.akumalib.util.EffectOwners;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.registries.DeferredHolder;
import xyz.pixelatedw.mineminenomi.api.damagesources.SourceElement;

public class EffectExamples {

    // --8<-- [start:register]
    public static final DeferredHolder<MobEffect, SaltedEffect> SALTED =
            MyContent.REGISTRY.registerEffect("Salted", SaltedEffect::new);
    // --8<-- [end:register]

    // --8<-- [start:hunger]
    /** 25 % less hunger for each level. */
    public static final DeferredHolder<MobEffect, SatietyEffect> WELL_FED =
            MyContent.REGISTRY.registerEffect("Well Fed",
                    () -> new SatietyEffect(0xE0B060, 0.25));
    // --8<-- [end:hunger]

    // --8<-- [start:group]
    public static final TagKey<MobEffect> MEAL =
            AkumaEffectGroups.exclusive(ResourceLocation.fromNamespaceAndPath("mymod", "meal"));
    // --8<-- [end:group]

    static void owners(LivingEntity target, LivingEntity charmer, LivingEntity attacker) {
        // --8<-- [start:owners]
        EffectOwners.set(target, SALTED, charmer);

        if (EffectOwners.isAppliedBy(target, SALTED, attacker)) {
            // the attacker is the one who salted the target
        }
        // --8<-- [end:owners]
    }

    static void states(LivingEntity target) {
        // --8<-- [start:states]
        if (AkumaStates.silenced(target)) {
            return;    // a song is not heard
        }
        // --8<-- [end:states]
    }

    static boolean oiled(LivingEntity body) { return false; }

    static void reactions() {
        // --8<-- [start:reactions]
        // once: fire hurts an oiled body half as much again
        AkumaReactions.on(SourceElement.FIRE, body -> oiled(body),
                (target, source, amount) -> amount * 1.5F);
        // --8<-- [end:reactions]
    }
}
