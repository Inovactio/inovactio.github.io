package com.example.mymod;

import com.inovactio.akumalib.api.entities.ai.FlightAbilityWrapperGoal;
import com.inovactio.akumalib.util.AkumaFlight;
import net.neoforged.neoforge.registries.DeferredHolder;
import xyz.pixelatedw.mineminenomi.api.abilities.Ability;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCategory;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityType;
import xyz.pixelatedw.mineminenomi.api.abilities.components.ContinuousComponent;

public class WingedPoint extends Ability {

    static DeferredHolder<AbilityCore<?>, AbilityCore<WingsAbility>> WINGS;

    private final ContinuousComponent continuousComponent = new ContinuousComponent(this);

    public WingedPoint(AbilityCore<WingedPoint> core) {
        super(core);
        // --8<-- [start:switch]
        this.continuousComponent
                .addStartEvent((user, ability) -> AkumaFlight.takeOff(user, WINGS))
                .addEndEvent((user, ability) -> AkumaFlight.land(user, WINGS));
        // --8<-- [end:switch]
    }

    static AbilityCore<WingsAbility> core(String id, String name) {
        return
        // --8<-- [start:npc]
        new AbilityCore.Builder<>(id, name, AbilityCategory.DEVIL_FRUITS, AbilityType.PASSIVE,
                WingsAbility::new)
                .addGoalWrapper((mob, core) -> new FlightAbilityWrapperGoal<>(mob, core))
        // --8<-- [end:npc]
                .build(MyMod.MODID);
    }
}
