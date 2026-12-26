package com.example.mymod;

import com.inovactio.akumalib.api.abilities.BlockPassageAbility;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.abilities.IAbility;

// --8<-- [start:main]
public class PhaseAbility extends BlockPassageAbility {

    public PhaseAbility(AbilityCore<PhaseAbility> core) {
        super(core);
        this.addUseEvent(this::onUse);
    }

    private void onUse(LivingEntity user, IAbility ability) {
        if (this.isPassing()) {
            this.endPassage(user);
        } else {
            this.startPassage(user, 160.0F);    // ticks at most
        }
    }

    /** Where the user goes this tick: along the walking keys, 0.22 block. */
    @Override
    protected Vec3 steer(LivingEntity user) {
        return walking(user).scale(0.22);
    }

    @Override
    protected void onPassageEnd(LivingEntity user) {
        this.cooldownComponent.startCooldown(user, 100.0F + this.passedTicks() / 2.0F);
    }
}
// --8<-- [end:main]
