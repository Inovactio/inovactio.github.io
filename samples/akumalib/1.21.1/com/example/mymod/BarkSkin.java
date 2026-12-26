package com.example.mymod;

import com.inovactio.akumalib.client.RecolouredSkins;
import com.inovactio.akumalib.client.SkinSwaps;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;

/** On the client only. */
public class BarkSkin {

    // --8<-- [start:bark]
    static void register() {
        SkinSwaps.register(SkinSwaps.FORM, player -> MyMorphs.HYBRID.get().isActive(player)
                ? RecolouredSkins.onBareSkin(player, "mymod/bark", BarkSkin::bark)
                : null);
    }

    /** The colour of one pixel of bare skin. `light` is 1 on plain skin, less in its shadows. */
    private static int bark(int x, int y, float light) {
        // the same pattern for everyone
        int base = ((x * 31 + y * 17) & 3) == 0 ? 0x5A3E22 : 0x7A5634;
        float shade = Math.min(1.2F, 0.6F + 0.4F * light);
        return RecolouredSkins.rgb(
                (base >> 16 & 0xFF) * shade, (base >> 8 & 0xFF) * shade,
                (base & 0xFF) * shade);
    }
    // --8<-- [end:bark]

    static ResourceLocation spreading(Player player, float progress) {
        // --8<-- [start:spread]
        int step = Math.round(progress * 8);    // 8 steps: one copy of the skin for each
        if (step == 0) {
            return null;
        }
        return RecolouredSkins.onBareSkin(player, "mymod/bark/" + step,
                // -1: left as it is
                (x, y, light) -> (x * 7 + y * 13) % 8 < step ? bark(x, y, light) : -1);
        // --8<-- [end:spread]
    }
}
