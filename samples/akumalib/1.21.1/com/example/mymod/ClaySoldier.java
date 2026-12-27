package com.example.mymod;

import com.inovactio.akumalib.api.abilities.SquadAbility;
import com.inovactio.akumalib.util.SummonedAllies;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.level.Level;

public class ClaySoldier extends Wolf {

    public ClaySoldier(EntityType<? extends ClaySoldier> type, Level level) {
        super(type, level);
    }

    // --8<-- [start:lost]
    /** It tells its squad that it is broken. */
    @Override
    public void die(DamageSource source) {
        LivingEntity owner = this.getOwner();
        if (owner != null) {
            SquadAbility.lost(owner, ClaySquadAbility.CORE.get(), 200);
        }
        super.die(source);
    }

    /** Once a second: it leaves if its squad is over. It may be far, or read from a save. */
    @Override
    public void aiStep() {
        super.aiStep();
        if (!this.level().isClientSide() && this.tickCount % 20 == 0) {
            LivingEntity owner = this.getOwner();
            if (owner == null || !SquadAbility.isOn(owner, ClaySquadAbility.CORE.get())) {
                SummonedAllies.leave(this);
            }
        }
    }
    // --8<-- [end:lost]
}
