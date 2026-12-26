package com.example.mymod;

import com.inovactio.akumalib.api.abilities.InstantDashAbility;
import com.inovactio.akumalib.util.AkumaAbilityHelper;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;

// --8<-- [start:main]
public class BlinkAbility extends InstantDashAbility {

    public BlinkAbility(AbilityCore<BlinkAbility> core) {
        super(core);
    }

    @Override public float GetDashDistance() { return 12.0F; }
    @Override public float GetDamage() { return AkumaAbilityHelper.scaledDamage(5.0F); }
    @Override public float GetChargeTime() { return 10.0F; }
    @Override public float GetCooldown() { return 120.0F; }
}
// --8<-- [end:main]
