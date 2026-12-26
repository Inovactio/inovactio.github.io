package com.example.mymod;

import com.inovactio.akumalib.api.abilities.ZoneAbility;
import java.awt.Color;
import java.util.List;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;

// --8<-- [start:zone]
public class FrostZoneAbility extends ZoneAbility {

    public FrostZoneAbility(AbilityCore<FrostZoneAbility> core) {
        super(core);
        this.maxZoneSize = 20;                        // blocks
        this.chargeTime = 100;                        // 5 seconds to grow
        this.zoneTime = 400.0F;                       // open for 20 seconds
        this.zoneColor = new Color(80, 160, 255, 75); // 75: see-through
        this.setEffectsTickInterval(20);              // once a second
    }

    /** For each enemy inside, once a second. */
    @Override
    protected void applyEffectToLivingEntityInZone(LivingEntity owner,
                                                   LivingEntity target) {
        this.applyOrRefresh(target, MobEffects.MOVEMENT_SLOWDOWN,
                40, 1, false, true);    // 2 seconds, Slowness II
    }

    /** Taken off everybody when the zone closes. */
    @Override
    protected List<Holder<MobEffect>> getZoneEffectsToClearOnEnd() {
        return List.of(MobEffects.MOVEMENT_SLOWDOWN);
    }
}
// --8<-- [end:zone]
