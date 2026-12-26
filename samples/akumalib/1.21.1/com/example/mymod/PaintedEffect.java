package com.example.mymod;

import com.inovactio.akumalib.api.effects.OverlayEffect;
import java.awt.Color;
import net.minecraft.world.effect.MobEffectCategory;

// --8<-- [start:main]
public class PaintedEffect extends OverlayEffect {

    public PaintedEffect() {
        super(MobEffectCategory.HARMFUL, 0xD04040, true);
    }

    @Override
    public Color getBodyOverlayColor(int duration, int amplifier) {
        return new Color(208, 64, 64, 150);    // 150: the skin still shows
    }
}
// --8<-- [end:main]
