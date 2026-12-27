package com.example.mymod;

import com.inovactio.akumalib.api.entities.projectiles.TransmutationProjectile;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import xyz.pixelatedw.mineminenomi.api.abilities.Ability;

// --8<-- [start:main]
public class TransmutingShot extends TransmutationProjectile {

    public TransmutingShot(EntityType<? extends TransmutingShot> type, Level level) {
        super(type, level);
    }

    public TransmutingShot(Level level, LivingEntity thrower, Ability ability) {
        super(MyEntities.TRANSMUTING_SHOT.get(), level, thrower, ability);
    }

    @Override
    protected Holder<MobEffect> getTransmutationEffect() {
        return MobEffects.MOVEMENT_SLOWDOWN;    // yours, here
    }
}
// --8<-- [end:main]
