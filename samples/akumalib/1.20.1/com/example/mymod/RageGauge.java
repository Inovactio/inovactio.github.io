package com.example.mymod;

import com.inovactio.akumalib.api.abilities.GaugePassiveAbility;
import net.minecraft.world.entity.LivingEntity;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;

// --8<-- [start:main]
public class RageGauge extends GaugePassiveAbility {

    public RageGauge(AbilityCore<RageGauge> core) {
        super(core, 100.0F, 0.0F, "rage");    // the most, the start, its name in the save
    }

    @Override
    protected String gaugeText() {
        return Math.round(this.getValue()) + "%";
    }

    /** From another ability: false, and nothing taken, when there is not enough. */
    public boolean payForBlow(LivingEntity user) {
        return this.spend(user, 25.0F);
    }
}
// --8<-- [end:main]
