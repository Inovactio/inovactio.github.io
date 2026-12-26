package com.example.mymod;

import com.inovactio.akumalib.api.abilities.AwakenedLines;
import net.minecraft.network.chat.Component;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.abilities.components.RangeComponent;

public class AwakenedTooltip {

    static final Component HITS = Component.translatable("ability.mymod.hits");

    static void lines(AbilityCore.Builder<GroundSlamAbility> builder) {
        // --8<-- [start:lines]
        builder.addAdvancedDescriptionLine(
                AwakenedLines.cooldown(200),
                AwakenedLines.damage(12, 18),
                AwakenedLines.range(6, 10, RangeComponent.RangeType.LINE),
                AwakenedLines.stat(HITS, 3, 5, null));
        // --8<-- [end:lines]
    }
}
