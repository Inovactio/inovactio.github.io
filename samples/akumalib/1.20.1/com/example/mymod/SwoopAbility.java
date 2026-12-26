package com.example.mymod;

import com.inovactio.akumalib.api.abilities.DiveStrikeAbility;
import com.inovactio.akumalib.util.AkumaAim;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.util.Result;

// --8<-- [start:main]
public class SwoopAbility extends DiveStrikeAbility {

    public SwoopAbility(AbilityCore<SwoopAbility> core) {
        super(core);
        this.addCanUseCheck((user, ability) -> user.onGround()
                ? Result.fail(Component.translatable("ability.mymod.needs_air"))
                : Result.success());
    }

    @Override protected float diveReach() { return 24.0F; }       // blocks
    @Override protected double diveSpeed() { return 1.8; }        // blocks a tick
    @Override protected int diveTicks() { return 30; }            // at most
    @Override protected double strikeReach() { return 1.6; }
    @Override protected float diveDamage() { return 12.0F; }      // real health
    @Override protected float diveCooldown() { return 160.0F; }

    @Override
    protected boolean mayStrike(LivingEntity user, LivingEntity other) {
        return !user.hasPassenger(other) && AkumaAim.mayFight(user, other, this.getCore());
    }
}
// --8<-- [end:main]
