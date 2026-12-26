package com.example.mymod;

import com.inovactio.akumalib.api.abilities.LeapStrikeAbility;
import com.inovactio.akumalib.util.AkumaAbilityHelper;
import com.inovactio.akumalib.util.AkumaAim;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;

// --8<-- [start:main]
public class PounceAbility extends LeapStrikeAbility {

    // 16 blocks at most, 1 block a tick upward, 100 ticks at most; not steered, no blow
    private static final Leap LEAP = new Leap(16.0F, 1.0, 100, false, false);

    public PounceAbility(AbilityCore<PounceAbility> core) {
        super(core);
    }

    @Override protected Leap leap() { return LEAP; }
    @Override protected float leapCooldown(LivingEntity user) { return 200.0F; }

    @Override
    protected void land(ServerLevel level, LivingEntity user) {
        for (LivingEntity target : AkumaAim.around(user, 3.0, this.getCore())) {
            AkumaAbilityHelper.hurtBurst(this.dealDamageComponent, user, target,
                    AkumaAbilityHelper.scaledDamage(10.0F));
        }
    }
}
// --8<-- [end:main]
