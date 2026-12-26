package com.example.mymod;

import com.inovactio.akumalib.api.common.AkumaLines;
import com.inovactio.akumalib.api.common.LineAnchor;
import com.inovactio.akumalib.api.common.LineStyle;
import java.util.UUID;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;

public class RopeExample {

    static void rope(Level level, LivingEntity user, LivingEntity target) {
        // --8<-- [start:rope]
        LineStyle rope = LineStyle.builder()
                .color(0xFFD8CFB8)
                .width(0.06F)
                .sag(0.4F)            // its middle hangs 0.4 blocks lower
                .striped(true)
                .build();

        UUID line =
                AkumaLines.open(level, LineAnchor.hand(user), LineAnchor.center(target), rope);

        // later, when the ability ends
        AkumaLines.close(level, line);
        // --8<-- [end:rope]
    }
}
