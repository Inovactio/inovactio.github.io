package com.example.mymod;

import com.inovactio.akumalib.api.abilities.GustAbility;
import com.inovactio.akumalib.util.AkumaAim;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Projectile;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;

// --8<-- [start:main]
public class GaleAbility extends GustAbility {

    public GaleAbility(AbilityCore<GaleAbility> core) {
        super(core);
    }

    @Override protected float gustRange() { return 12.0F; }       // blocks
    @Override protected float gustHalfAngle() { return 35.0F; }   // degrees to each side
    @Override protected float gustDamage() { return 4.0F; }       // real health
    @Override protected float gustCooldown() { return 120.0F; }

    @Override
    protected boolean mayStrike(LivingEntity user, LivingEntity other) {
        return AkumaAim.mayFight(user, other, this.getCore());
    }

    /** Arrows go back to whoever shot them. */
    @Override
    protected boolean turnsBack(LivingEntity user, Projectile projectile) {
        return projectile instanceof AbstractArrow;
    }
}
// --8<-- [end:main]
