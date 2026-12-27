package com.example.mymod;

import com.inovactio.akumalib.api.entities.projectiles.BoomerangProjectile;
import com.inovactio.akumalib.util.AkumaAbilityHelper;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import xyz.pixelatedw.mineminenomi.api.abilities.IAbility;

// --8<-- [start:main]
public class BoneProjectile extends BoomerangProjectile {

    /** The game makes the entity with this one. */
    public BoneProjectile(EntityType<? extends BoneProjectile> type, Level level) {
        super(type, level);
    }

    /** Your ability throws it with this one. */
    public BoneProjectile(Level level, LivingEntity thrower, IAbility ability) {
        super(MyEntities.BONE.get(), level, thrower, ability);
        // on the way out, and back
        this.setDamage(AkumaAbilityHelper.scaledDamage(6.0F));
        this.setOutboundTicks(15);                                // then it turns
    }
}
// --8<-- [end:main]
