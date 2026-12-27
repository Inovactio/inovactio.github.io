package com.example.mymod;

import com.inovactio.akumalib.api.events.world.BarkeeperRumourEvent;
import net.minecraft.network.chat.Component;

public class RumourEvents {

    // --8<-- [start:main]
    /** Your listener, on the game's bus: what the barkeeper is about to say. */
    static void onRumour(BarkeeperRumourEvent.Rumour event) {
        if (event.getRumour() == null) {
            event.setRumour(Component.literal("Nobody dares to sail east these days."));
        }
    }
    // --8<-- [end:main]
}
