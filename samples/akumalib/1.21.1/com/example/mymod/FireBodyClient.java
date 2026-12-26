package com.example.mymod;

import com.inovactio.akumalib.api.renderers.DodgeMatter;
import com.inovactio.akumalib.api.renderers.DodgeMatters;

public class FireBodyClient {

    // --8<-- [start:matter]
    /** In your client setup. */
    static void register() {
        DodgeMatters.register(FireBodyAbility.MATTER, DodgeMatter.of(DodgeMatter.Family.BURNS,
                        // darkest to brightest
                        0x781A0C, 0xCE2C0E, 0xF26412, 0xFF9C1E, 0xFFD446, 0xFFF4B2)
                .shining());    // lit by itself
    }
    // --8<-- [end:matter]
}
