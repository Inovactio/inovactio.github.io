package com.example.mymod;

import com.inovactio.akumalib.api.renderers.AirEffects;
import com.inovactio.akumalib.api.renderers.EffectCanvas;
import com.inovactio.akumalib.api.renderers.LightEffects;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.world.phys.Vec3;

public class BallDrawing {

    static void ball(EffectCanvas canvas, Vec3 at, double r) {
        // --8<-- [start:ball]
        // a black ball and its light
        AirEffects.ball(
                canvas, at, r, AirEffects.Skin.PLAIN, 20, 12, 0xFF050609,
                LightTexture.FULL_BRIGHT);
        AirEffects.halo(canvas, at, r, 0xFFD6DCE8);
        // --8<-- [end:ball]
    }

    static void bolt(EffectCanvas canvas, Vec3 hand, Vec3 target, float age) {
        // --8<-- [start:bolt]
        // the heart, the edge
        LightEffects.Light blue = new LightEffects.Light(0xFFFFFFFF, 0xFF54A4FF);
        LightEffects.lightning(
                canvas, hand, target, 0.12, 10, 3, 0.07, (int) (age / 2.0F), blue, 1.0F);
        // --8<-- [end:bolt]
    }
}
