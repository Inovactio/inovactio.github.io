package com.example.mymod;

import com.inovactio.akumalib.util.AkumaTargeting;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import xyz.pixelatedw.mineminenomi.api.abilities.Ability;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.abilities.components.ContinuousComponent;

public class SandFunnelAbility extends Ability {

    private final ContinuousComponent continuous = new ContinuousComponent(this, true)
            .addStartEvent((user, ability) -> this.start(user))
            .addTickEvent((user, ability) -> this.steer(user))
            .addEndEvent((user, ability) -> this.end(user));
    private SandFunnel funnel;

    // --8<-- [start:main]
    private void start(LivingEntity user) {
        Vec3 at = user.position().add(user.getLookAngle().multiply(6.0D, 0.0D, 6.0D));
        this.funnel = new SandFunnel(user.level(), user);
        this.funnel.setSize(8.0F);
        this.funnel.setMaxLife(260);    // more than the ability lasts
        this.funnel.setPos(at);
        user.level().addFreshEntity(this.funnel);
    }

    /** Every tick: it goes where the user looks. */
    private void steer(LivingEntity user) {
        if (this.funnel != null) {
            this.funnel.setVector(AkumaTargeting.aimPoint(user, 32.0D));
        }
    }

    private void end(LivingEntity user) {
        if (this.funnel != null) {
            this.funnel.discard();
        }
    }
    // --8<-- [end:main]

    public SandFunnelAbility(AbilityCore<SandFunnelAbility> core) {
        super(core);
        this.addComponents(this.continuous);
        this.addUseEvent((user, ability) -> this.continuous.triggerContinuity(user, 200.0F));
    }
}
