package com.example.mymod;

import com.inovactio.akumalib.api.abilities.BurrowAbility;
import com.inovactio.akumalib.util.AkumaAbilityHelper;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import xyz.pixelatedw.mineminenomi.api.WyHelper;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.abilities.IAbility;
import xyz.pixelatedw.mineminenomi.api.abilities.components.DealDamageComponent;
import xyz.pixelatedw.mineminenomi.api.helpers.AbilityHelper;

// --8<-- [start:main]
public class MoleDiveAbility extends BurrowAbility {

    private final DealDamageComponent dealDamageComponent = new DealDamageComponent(this);

    public MoleDiveAbility(AbilityCore<MoleDiveAbility> core) {
        super(core, Mode.PASS);
        this.addComponents(this.dealDamageComponent);
        this.addUseEvent(this::onUse);
    }

    private void onUse(LivingEntity user, IAbility ability) {
        if (this.isPassing()) {
            this.endBurrow(user);                  // a second press: up, here
        } else if (!this.startBurrow(user, 200.0F)) {
            WyHelper.sendMessage(user,
                    Component.translatable("ability.mymod.needs_soft_ground"));
        }
    }

    @Override protected double pace(LivingEntity user) { return 0.25; }    // blocks a tick
    @Override protected int perception(LivingEntity user) { return 8; }    // outlined

    /** Out of the ground: `under` is the body the user came up under, or null. */
    @Override
    protected void onBurst(ServerLevel level, LivingEntity user, LivingEntity under) {
        if (under != null && AkumaAbilityHelper.hurtBurst(this.dealDamageComponent, user, under,
                AkumaAbilityHelper.scaledDamage(12.0F))) {
            AbilityHelper.setDeltaMovement(under, 0.0, 0.9, 0.0);
        }
    }

    @Override
    protected void onBurrowEnd(LivingEntity user) {
        this.cooldownComponent.startCooldown(user, 120.0F);
    }
}
// --8<-- [end:main]
