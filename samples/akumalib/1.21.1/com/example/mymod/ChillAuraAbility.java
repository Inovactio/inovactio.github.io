package com.example.mymod;

import com.inovactio.akumalib.api.abilities.AuraAbility;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;

// --8<-- [start:main]
public class ChillAuraAbility extends AuraAbility {

    public ChillAuraAbility(AbilityCore<ChillAuraAbility> core) {
        super(core);
    }

    @Override
    protected void applyAuraEffect(LivingEntity owner, LivingEntity target) {
        target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 60, 0));
    }

    @Override protected double getAuraRadius() { return 6.0; }
    /** Once a second. */
    @Override protected int getEffectTickInterval() { return 20; }

    /** One time in two. */
    @Override
    protected double getChance(LivingEntity owner, LivingEntity target) {
        return 0.5;
    }
}
// --8<-- [end:main]
