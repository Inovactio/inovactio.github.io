package com.example.mymod;

import com.inovactio.akumalib.api.entities.HoldingSphereEntity;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;

// --8<-- [start:main]
public class MudSphere extends HoldingSphereEntity {

    public MudSphere(EntityType<? extends MudSphere> type, Level level) {
        super(type, level);
    }

    public MudSphere(
            Level level, LivingEntity target, LivingEntity owner, AbilityCore<?> core) {
        // 4 health points as it closes, then 2 every second
        super(MyEntities.MUD_SPHERE.get(), level, target, owner, core, 4.0F, 2.0F);
    }

    /** Every tick, once it is shut. */
    @Override
    protected void whileShut(LivingEntity target) {
        target.addEffect(
                new MobEffectInstance(MobEffects.BLINDNESS, 30, 0, false, false));
    }

    @Override
    protected void onShut(LivingEntity target) {
        this.playSound(SoundEvents.MUD_PLACE, 1.2F, 0.6F);
    }
}
// --8<-- [end:main]
