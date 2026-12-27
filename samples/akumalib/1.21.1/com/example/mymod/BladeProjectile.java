package com.example.mymod;

import com.inovactio.akumalib.api.entities.projectiles.LatchingProjectile;
import com.inovactio.akumalib.util.AkumaAbilityHelper;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import xyz.pixelatedw.mineminenomi.api.abilities.IAbility;

// --8<-- [start:main]
public class BladeProjectile extends LatchingProjectile {

    public BladeProjectile(EntityType<? extends BladeProjectile> type, Level level) {
        super(type, level);
    }

    public BladeProjectile(Level level, LivingEntity thrower, IAbility ability) {
        super(MyEntities.BLADE.get(), level, thrower, ability);
        this.setDamage(AkumaAbilityHelper.scaledDamage(3.0F));
        this.setLatchHits(3, 11);    // three blows, 11 ticks apart
    }

    /** After each blow: a mark and a sound if you leave it out. */
    @Override
    protected void onLatchedHit(LivingEntity target, int index) {
        target.playSound(SoundEvents.SHEEP_SHEAR, 1.0F, 1.2F);
    }
}
// --8<-- [end:main]
