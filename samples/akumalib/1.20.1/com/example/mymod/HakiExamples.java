package com.example.mymod;

import com.inovactio.akumalib.util.HakiCost;
import xyz.pixelatedw.mineminenomi.abilities.haki.BusoshokuHakiFullBodyHardeningAbility;
import xyz.pixelatedw.mineminenomi.api.abilities.Ability;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityDescriptionLine;
import xyz.pixelatedw.mineminenomi.api.abilities.components.CooldownComponent;

public class HakiExamples extends Ability {

    private static final float COOLDOWN = 100.0F;

    // --8<-- [start:pay]
    public HakiExamples(AbilityCore<HakiExamples> core) {
        super(core);
        HakiCost.perUse(this, 200);     // a blow: 200 of the gauge each time
        // a form or a stance, after addComponents(...): HakiCost.perTick(this, 1);
    }
    // --8<-- [end:pay]

    static void core(AbilityCore.Builder<HakiExamples> builder) {
        // --8<-- [start:core]
        builder.setUnlockCheck(((AbilityCore.ICanUnlock) MySupport::hasFruit)
                        .and(HakiCost.afterMastery(BusoshokuHakiFullBodyHardeningAbility.INSTANCE)))
                .addAdvancedDescriptionLine(AbilityDescriptionLine.NEW_LINE, HakiCost.MASTERY)
                .addAdvancedDescriptionLine(AbilityDescriptionLine.NEW_LINE,
                        CooldownComponent.getTooltip(COOLDOWN), HakiCost.tooltip(200));
        // --8<-- [end:core]
    }
}
