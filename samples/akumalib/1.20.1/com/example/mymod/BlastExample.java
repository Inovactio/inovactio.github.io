package com.example.mymod;

import com.inovactio.akumalib.api.abilities.SwellingBlastAbility;
import com.inovactio.akumalib.util.AkumaAbilityHelper;
import java.util.Set;
import java.util.UUID;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.abilities.components.DealDamageComponent;

public class BlastExample extends SwellingBlastAbility {

    private final DealDamageComponent dealDamageComponent = new DealDamageComponent(this);

    public BlastExample(AbilityCore<BlastExample> core) {
        super(core);
        this.addComponents(this.dealDamageComponent);
    }

    // --8<-- [start:blast]
    /** When your beam ends, at that point. Those the beam has struck are spared. */
    private void burst(LivingEntity user, Vec3 end, Set<UUID> struckByBeam) {
        this.startBlast(user, end, 12.0, 60, struckByBeam);    // 12 blocks, in 60 ticks
    }

    @Override
    protected void strikeInBlast(LivingEntity user, LivingEntity target) {
        AkumaAbilityHelper.hurtBurst(this.dealDamageComponent, user, target,
                AkumaAbilityHelper.scaledDamage(30.0F));
    }

    @Override
    protected void onBlastTick(ServerLevel level, LivingEntity user, Vec3 centre, double reach) {
        // particles and sounds, at the front
    }
    // --8<-- [end:blast]
}
