package com.example.mymod;

import com.inovactio.akumalib.api.abilities.RushThroughAbility;
import com.inovactio.akumalib.util.AkumaAim;
import net.minecraft.world.entity.LivingEntity;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;

// --8<-- [start:main]
public class SkewerAbility extends RushThroughAbility {

    public SkewerAbility(AbilityCore<SkewerAbility> core) {
        super(core);
    }

    @Override protected int windUpTicks() { return 6; }
    @Override protected double rushReach(LivingEntity user) { return 16.0; }    // blocks
    @Override protected double rushSpeed() { return 2.0; }                // blocks a tick
    @Override protected double rushWidth() { return 3.0; }
    @Override protected float rushDamage(LivingEntity user) { return 20.0F; }   // real health
    @Override protected float rushCooldown() { return 240.0F; }

    @Override
    protected boolean mayStrike(LivingEntity user, LivingEntity other) {
        return !user.hasPassenger(other) && AkumaAim.mayFight(user, other, this.getCore());
    }
}
// --8<-- [end:main]
