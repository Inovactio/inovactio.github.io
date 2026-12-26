package com.example.mymod;

import com.inovactio.akumalib.api.effects.MarkerEffect;
import net.minecraft.world.effect.MobEffectCategory;

// --8<-- [start:main]
public class SaltedEffect extends MarkerEffect {

    public SaltedEffect() {
        // harmful, the colour of its particles, and true: milk takes it off
        super(MobEffectCategory.HARMFUL, 0xE8E8E8, true);
    }
}
// --8<-- [end:main]
