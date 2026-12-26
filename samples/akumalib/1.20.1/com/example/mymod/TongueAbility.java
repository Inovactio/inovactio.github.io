package com.example.mymod;

import com.inovactio.akumalib.api.abilities.GrabAbility;
import net.minecraft.world.entity.LivingEntity;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;

public class TongueAbility extends GrabAbility {

    public TongueAbility(AbilityCore<TongueAbility> core) {
        super(core, 20.0F, 60.0F, 200.0F, 2.0F);
    }

    // --8<-- [start:ranged]
    /** Called by your projectile, server side, when it touches a body. */
    public boolean caught(LivingEntity user, LivingEntity target) {
        return this.beginGrab(user, target);
    }
    // --8<-- [end:ranged]

    @Override
    protected void onRelease(LivingEntity user, LivingEntity target, boolean completed) {
    }
}
