package com.example.mymod;

import com.inovactio.akumalib.api.abilities.MoveAbility;
import com.inovactio.akumalib.util.AkumaAbilityHelper;
import com.inovactio.akumalib.util.AkumaMotion;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;

// --8<-- [start:main]
public class RamAbility extends MoveAbility {

    public RamAbility(AbilityCore<RamAbility> core) {
        super(core);
    }

    @Override public float getDashCooldown() { return 160.0F; }
    @Override public float getDamage() { return AkumaAbilityHelper.scaledDamage(6.0F); }
    @Override public float getRange() { return 1.5F; }     // blocks around the user
    @Override public double getSpeed() { return 1.8; }     // blocks a tick
    @Override public int getHoldTime() { return 10; }      // ticks

    /** For each blow that landed. */
    @Override
    public void onTargetHit(LivingEntity user, LivingEntity target, float damage,
                            DamageSource source) {
        AkumaMotion.shoveAway(user, target, 0.8, 0.35);
    }
}
// --8<-- [end:main]
