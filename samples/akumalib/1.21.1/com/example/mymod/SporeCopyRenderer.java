package com.example.mymod;

import com.inovactio.akumalib.api.renderers.PlayerCopyRenderer;
import com.inovactio.akumalib.client.RecolouredSkins;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

// --8<-- [start:main]
/** On the client only. */
public class SporeCopyRenderer extends PlayerCopyRenderer<SporeCopy> {

    public SporeCopyRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    /** The skin of its maker, turned to purple. `null`: his skin as it is. */
    @Override
    protected ResourceLocation skinOf(AbstractClientPlayer maker) {
        return RecolouredSkins.of(maker, "mymod/spore_copy", (r, g, b) -> {
            float light = RecolouredSkins.luminance(r, g, b);
            return RecolouredSkins.rgb(light * 0.57F, light * 0.38F, light * 0.74F);
        });
    }
}
// --8<-- [end:main]
