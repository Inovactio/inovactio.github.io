package com.example.mymod;

import com.inovactio.akumalib.api.common.EffectBudget;
import com.inovactio.akumalib.api.common.GroundTrace;
import com.inovactio.akumalib.api.renderers.EffectCanvas;
import com.inovactio.akumalib.api.renderers.ZoneEffects;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;

// --8<-- [start:main]
/** On the client only. Here a ring of fire that stays in place. */
public class ZoneDrawing {

    private static final ZoneEffects.Plates FLAMES = new ZoneEffects.Plates(
            ResourceLocation.fromNamespaceAndPath("mymod", "textures/effects/flames.png"),
            null,                        // no second drawing over it
            8, 2.0F,                     // 8 images in the texture, 2 ticks each
            // 40 flames, from 0.8 to 1.6 blocks high, 1 wide, leaning in a little
            40, 0.8F, 1.6F, 1.0F, 0.2F,
            ZoneEffects.Stand.CROSSED);

    private final Vec3 centre;
    private final double radius;
    private GroundTrace edge;

    public ZoneDrawing(Vec3 centre, double radius) {
        this.centre = centre;
        this.radius = radius;
    }

    /** Each client tick: the edge follows the ground. */
    public void tick(Level level, int age) {
        if (this.edge == null || age % 10 == 0) {
            this.edge = GroundTrace.circle(level, this.centre, this.radius, 48, 4.0);
        }
    }

    /** Each frame, from your listener of RenderLevelStageEvent. */
    public void draw(RenderLevelStageEvent event, float age, float grown) {
        RenderLevelStageEvent.Stage now = event.getStage();
        if (this.edge == null || EffectCanvas.inShadows()
                || now != RenderLevelStageEvent.Stage.AFTER_TRANSLUCENT_BLOCKS) {
            return;
        }
        MultiBufferSource.BufferSource buffers =
                Minecraft.getInstance().renderBuffers().bufferSource();
        EffectCanvas canvas = EffectCanvas.of(event, buffers);
        // less when there are many
        EffectBudget.Detail detail = canvas.detail(this.centre, this.radius);

        ZoneEffects.rim(canvas, this.edge, 0.0625F, 0xFFFF9A28, LightTexture.FULL_BRIGHT);
        ZoneEffects.plates(
                canvas, this.edge, FLAMES, age, grown, detail, 0xFFFFFFFF,
                LightTexture.FULL_BRIGHT);
        buffers.endBatch();
    }
}
// --8<-- [end:main]
