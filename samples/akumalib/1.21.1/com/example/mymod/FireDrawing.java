package com.example.mymod;

import com.inovactio.akumalib.api.common.EffectBudget;
import com.inovactio.akumalib.api.common.GroundLight;
import com.inovactio.akumalib.api.common.GroundTrace;
import com.inovactio.akumalib.api.renderers.EffectCanvas;
import com.inovactio.akumalib.api.renderers.FireBrush;
import com.inovactio.akumalib.api.renderers.SheetBrush;
import net.minecraft.client.renderer.MultiBufferSource.BufferSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;

public class FireDrawing {

    // --8<-- [start:blast]
    static void blast(
            RenderLevelStageEvent event, EffectCanvas canvas, BufferSource buffers,
            Vec3 at, double radius, GroundTrace edge, float age, int seed) {
        EffectBudget.Detail detail = canvas.detail(at, radius);
        for (int pass = 0; pass < SheetBrush.passes(); pass++) {    // two with a shader pack
            FireBrush fire =
                    FireBrush.of(pass, event.getPoseStack().last(), buffers, canvas.camera());
            // full size after 4 ticks
            double now = 0.97 * radius * FireBrush.grown(age, 4.0F);
            // gone after 18
            double left = Math.max(0.0, Math.min(1.0, (18.0F - age) / 9.0F));
            fire.blast(at, now, left, edge, age, seed, detail);
            buffers.endBatch();
        }
    }
    // --8<-- [end:blast]

    // --8<-- [start:light]
    private GroundLight glow;

    /** Each client tick. */
    void tick(Level level, Vec3 at, double radius, int age) {
        if (age % 5 == 0) {
            this.glow = GroundLight.of(level, at, radius);
        }
    }

    /** Each frame, before the fire. */
    void light(EffectCanvas canvas, BufferSource buffers) {
        if (this.glow != null) {                      // null: no ground under the fire
            canvas.light(this.glow, 0x40FF9A28);      // the first two digits are its strength
            buffers.endBatch();
        }
    }
    // --8<-- [end:light]
}
