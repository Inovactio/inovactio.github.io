package com.example.mymod;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import xyz.pixelatedw.mineminenomi.api.entities.NuProjectileEntity;

public class OwnProjectile extends NuProjectileEntity {

    public OwnProjectile(EntityType<? extends OwnProjectile> type, Level level) {
        super(type, level);
    }

    // --8<-- [start:hit]
    private boolean done;

    /** On a body. */
    @Override
    public void onHitEntity(EntityHitResult hit) {
        super.onHitEntity(hit);    // the damage, the push, the end of the projectile
        // once, and not where the place is protected
        if (!this.done && this.canHurtInProtectedArea(hit)
                && hit.getEntity() instanceof LivingEntity target) {
            this.done = true;
            target.igniteForSeconds(3.0F);
        }
    }
    // --8<-- [end:hit]
}
