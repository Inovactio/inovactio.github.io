package com.example.mymod;

import com.inovactio.akumalib.api.abilities.WaveAbility;
import com.inovactio.akumalib.util.AkumaAim;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;

// --8<-- [start:main]
public class MudWaveAbility extends WaveAbility {

    public MudWaveAbility(AbilityCore<MudWaveAbility> core) {
        super(core);
    }

    @Override protected int runTicks() { return 10; }            // 1 block a tick: 10 blocks
    @Override protected double halfWidth() { return 2.5; }       // to each side
    @Override protected float waveDamage() { return 12.0F; }     // real health
    @Override protected float waveCooldown() { return 240.0F; }

    @Override
    protected boolean mayHit(LivingEntity user, LivingEntity target) {
        return AkumaAim.mayFight(user, target, this.getCore());
    }

    @Override
    protected void onWaveHit(LivingEntity user, LivingEntity target) {
        target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 80, 1), user);
    }
}
// --8<-- [end:main]
