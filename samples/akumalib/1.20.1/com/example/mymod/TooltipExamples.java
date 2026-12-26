package com.example.mymod;

import com.inovactio.akumalib.util.AkumaAbilityHelper;
import com.inovactio.akumalib.util.AkumaSourceTooltip;
import com.inovactio.akumalib.util.ToolTipHelper;
import com.inovactio.akumalib.util.tooltip.AwakenTooltipHelper;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityDescriptionLine;
import xyz.pixelatedw.mineminenomi.api.abilities.components.CooldownComponent;
import xyz.pixelatedw.mineminenomi.api.abilities.components.DealDamageComponent;

public class TooltipExamples {

    private static final float COOLDOWN = 100.0F, DAMAGE = 8.0F;

    static void lines(AbilityCore.Builder<GroundSlamAbility> builder) {
        // --8<-- [start:lines]
        builder.addAdvancedDescriptionLine(AbilityDescriptionLine.NEW_LINE,
                        CooldownComponent.getTooltip(COOLDOWN),
                        DealDamageComponent.getTooltip(AkumaAbilityHelper.scaledDamage(DAMAGE)),
                        AkumaSourceTooltip.iconless(),              // "Source Rubber"
                        AkumaSourceTooltip.pierces(true, true));    // "Pierces Armour, Logia"
        // --8<-- [end:lines]
        // --8<-- [start:zone]
        builder.addAdvancedDescriptionLine(AbilityDescriptionLine.NEW_LINE,
                AwakenTooltipHelper.getZoneRadiusTooltip(20),
                AwakenTooltipHelper.getEffectTickTooltip(20));
        // --8<-- [end:zone]
        // --8<-- [start:explosion]
        builder.addAdvancedDescriptionLine(ToolTipHelper.getExplosionTooltips(3.0F, 5.0F, 20.0F));
        // --8<-- [end:explosion]
    }
}
