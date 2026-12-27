package com.example.mymod;

import com.inovactio.akumalib.api.entities.ai.NpcFlight;
import java.util.function.Supplier;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;

public class NpcFlightExamples {

    static AbilityCore.Builder<WingsAbility> fly(AbilityCore.Builder<WingsAbility> builder) {
        // --8<-- [start:goal]
        return builder.addGoalWrapper(NpcFlight::goal);
        // --8<-- [end:goal]
    }

    static void declare(Supplier<AbilityCore<WingsAbility>> flight) {
        // --8<-- [start:orbit]
        // once: this one circles over its target instead
        NpcFlight.declare(flight, NpcFlight.Behaviour.ORBIT);
        // --8<-- [end:orbit]
    }
}
