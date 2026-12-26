package com.example.mymod;

import com.inovactio.akumalib.api.common.SwallowedBodies;
import com.inovactio.akumalib.util.Suction;
import net.minecraft.world.entity.LivingEntity;
import xyz.pixelatedw.mineminenomi.api.abilities.Ability;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.abilities.IAbility;
import xyz.pixelatedw.mineminenomi.api.abilities.components.ContinuousComponent;

public class InhaleAbility extends Ability {

    // --8<-- [start:suction]
    // 16 blocks, a cone of 50 degrees; 10 health points lost to blows in the face stop it
    private static final Suction BREATH =
            Suction.builder().range(16.0).cone(50.0F).choke(10.0F).build();

    private final ContinuousComponent continuousComponent = new ContinuousComponent(this)
            .addStartEvent(this::onStart)
            .addTickEvent(this::onTick)
            .addEndEvent(this::onEnd);
    private Suction.Breath breath;

    private void onStart(LivingEntity user, IAbility ability) {
        if (!user.level().isClientSide()) {
            this.breath = BREATH.begin(user, this.getCore());
        }
    }

    private void onTick(LivingEntity user, IAbility ability) {
        if (this.breath == null) return;
        this.breath.tick(user.getEyePosition(), user.getLookAngle());
        if (this.breath.isChoked()) {
            this.continuousComponent.stopContinuity(user);
        }
        for (LivingEntity body : this.breath.caught()) {
            // it is at the mouth: bite it, swallow it, throw it back
        }
    }

    private void onEnd(LivingEntity user, IAbility ability) {
        if (this.breath != null) this.breath.end();
        this.breath = null;
    }
    // --8<-- [end:suction]

    // --8<-- [start:swallow]
    // 3 seconds at most for a player, 8 for a creature or an NPC
    private static final SwallowedBodies.Spec SWALLOW = SwallowedBodies.Spec.of(60, 160, 160)
            .crush(2.0F)               // health points a second
            .maxSize(2.0F)             // refuses who is more than twice the user's size
            .respite(120)              // 6 seconds before the same user takes them again
            .spit(8.0F, 1.1, 0.4);     // spat out: 8 health points, and thrown

    private void swallow(LivingEntity user, LivingEntity target) {
        if (SwallowedBodies.swallow(user, target, SWALLOW) == SwallowedBodies.Outcome.TOO_BIG) {
            // hit it instead
        }
    }

    private void spitOut(LivingEntity user) {
        SwallowedBodies.spitAll(user, user.getEyePosition(), user.getLookAngle());
        SwallowedBodies.forgetContacts(user);
    }
    // --8<-- [end:swallow]

    public InhaleAbility(AbilityCore<InhaleAbility> core) {
        super(core);
        this.addComponents(this.continuousComponent);
        this.addUseEvent((user, ability) -> this.continuousComponent.triggerContinuity(user, 100.0F));
    }
}
