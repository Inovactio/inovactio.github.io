package com.example.mymod;

import com.inovactio.akumalib.util.AkumaAim;
import com.inovactio.akumalib.util.AkumaSweep;
import com.inovactio.akumalib.util.LateSteps;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import xyz.pixelatedw.mineminenomi.api.abilities.Ability;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.abilities.IAbility;
import xyz.pixelatedw.mineminenomi.api.helpers.AbilityHelper;

public class RushExamples extends Ability {

    private final Set<UUID> struck = new HashSet<>();

    public RushExamples(AbilityCore<RushExamples> core) {
        super(core);
    }

    // --8<-- [start:sweep]
    /** Whoever the user went through between two places, the nearest first. */
    private void strike(LivingEntity user, Vec3 from) {
        if (!(user.level() instanceof ServerLevel level)) return;    // it ticks on both sides
        for (LivingEntity body : AkumaSweep.met(level, user,
                from, user.position(), 1.5, other -> !this.struck.contains(other.getUUID())
                        && AkumaAim.mayFight(user, other, this.getCore()))) {
            this.struck.add(body.getUUID());
            // your blow
        }
    }
    // --8<-- [end:sweep]

    // --8<-- [start:late]
    private final LateSteps steps = new LateSteps();

    private void onStart(LivingEntity user, IAbility ability) {
        this.struck.clear();
        this.steps.start(user);
    }

    private void onTick(LivingEntity user, IAbility ability) {
        Vec3 from = this.steps.heard(user);    // where the server last heard of them
        AbilityHelper.setDeltaMovement(user, user.getLookAngle().scale(1.5));
        this.steps.sent(1.5);                  // how long this step is
        this.strike(user, from);
    }

    private void onEnd(LivingEntity user, IAbility ability) {
        this.steps.finish(user, from -> this.strike(user, from));
    }
    // --8<-- [end:late]
}
