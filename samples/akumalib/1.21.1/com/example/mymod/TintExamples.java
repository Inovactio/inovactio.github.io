package com.example.mymod;

import com.inovactio.akumalib.api.entities.morph.FormTints;
import java.util.EnumSet;
import net.minecraft.world.entity.player.Player;

public class TintExamples {

    static void tint(Player player) {
        // --8<-- [start:tint]
        FormTints.set(player, new FormTints.Layer(0xFF66CC, 0.6F, FormTints.Mode.OVERLAY),
                EnumSet.of(FormTints.Part.HEAD));

        FormTints.clear(player, EnumSet.allOf(FormTints.Part.class));
        // --8<-- [end:tint]
    }
}
