package com.example.mymod;

import com.inovactio.akumalib.util.AbilityLifecycle;
import com.inovactio.akumalib.util.AbilityProgress;
import com.inovactio.akumalib.util.AkumaTickQueue;
import com.inovactio.akumalib.util.GatedUnlocks;
import com.inovactio.akumalib.util.ServerScopedMap;
import com.inovactio.akumalib.util.SharedCooldowns;
import com.inovactio.akumalib.util.TimeMarks;
import java.util.UUID;
import net.minecraft.world.entity.LivingEntity;
import xyz.pixelatedw.mineminenomi.api.abilities.Ability;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.abilities.IAbility;
import xyz.pixelatedw.mineminenomi.api.abilities.components.ContinuousComponent;

public class HelperExamples extends Ability {

    private static final int STRIKE_AT = 5;

    private final ContinuousComponent continuousComponent = new ContinuousComponent(this)
            .addStartEvent(this::onStart)
            .addTickEvent(this::onTick);

    public HelperExamples(AbilityCore<HelperExamples> core) {
        super(core);
        this.addComponents(this.continuousComponent);
    }

    // --8<-- [start:marks]
    private final TimeMarks marks = new TimeMarks();

    private void onStart(LivingEntity user, IAbility ability) {
        this.marks.reset();
    }

    private void onTick(LivingEntity user, IAbility ability) {
        this.marks.at(this.continuousComponent.getContinueTime());
        if (this.marks.passed(STRIKE_AT)) {
            // once, at tick 5
        }
        if (this.marks.passedEvery(2)) {
            // at 2, 4, 6...
        }
    }
    // --8<-- [end:marks]

    static void strike(LivingEntity user, LivingEntity target) { }

    static void queue(LivingEntity user, LivingEntity target) {
        // --8<-- [start:queue]
        AkumaTickQueue.run(() -> strike(user, target));          // at the end of this tick
        AkumaTickQueue.runIn(30, () -> strike(user, target));    // 30 ticks from now
        // --8<-- [end:queue]
    }

    // --8<-- [start:map]
    /** Emptied when the server stops, and of a player when they leave. */
    private static final ServerScopedMap<UUID, Long> LAST_USE = ServerScopedMap.perPlayer();
    // --8<-- [end:map]

    static void setup() {
        // --8<-- [start:setup]
        // all of these once, in your mod's constructor
        AbilityLifecycle.stopOnDeath(MyMod.MODID);
        SharedCooldowns.link(MyAbilities.CLAW_STRIKE, MyAbilities.CLAW_FLURRY);
        GatedUnlocks.recheck(MySupport::hasFruit, MyAbilities.CLAW_STRIKE);
        // --8<-- [end:setup]
    }

    static void progress(LivingEntity entity, float partialTick) {
        // --8<-- [start:progress]
        float done = AbilityProgress.fraction(entity, MyAbilities.CLAW_STRIKE.get(),
                20.0F, partialTick);
        float lift = AbilityProgress.riseFall(done, 0.4F);    // up over the first 40 %, then down
        // --8<-- [end:progress]
    }
}
