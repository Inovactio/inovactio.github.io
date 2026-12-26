package com.example.mymod;

import com.inovactio.akumalib.api.abilities.CarryAbility;
import com.inovactio.akumalib.util.AkumaAim;
import com.inovactio.akumalib.util.AkumaMotion;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;

// --8<-- [start:main]
public class LiftAbility extends CarryAbility {

    public LiftAbility(AbilityCore<LiftAbility> core) {
        super(core);
    }

    @Override
    protected LivingEntity findTarget(LivingEntity user) {
        return AkumaAim.inSight(user, 4.0F, this.getCore());
    }

    /** Where the body is held: over the head. */
    @Override
    protected Vec3 holdPoint(LivingEntity user, LivingEntity target) {
        return user.position().add(0.0, user.getBbHeight() + 0.2, 0.0);
    }

    /** 8 health points of the carried body's own blows free it. */
    @Override
    protected Escape getEscape() {
        return Escape.afterDamage(8.0F);
    }

    @Override
    protected void onCarryEnd(LivingEntity user, LivingEntity target, End end) {
        if (target != null && end == End.LET_GO) {    // a second press: thrown
            AkumaMotion.shoveAlong(target, user.getLookAngle(), 1.4, 0.4);
        }
    }
}
// --8<-- [end:main]
