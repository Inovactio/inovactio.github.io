package com.example.mymod;

import com.inovactio.akumalib.api.abilities.SecretAbilities;

public class SecretExamples {

    static void setup() {
        // --8<-- [start:secret]
        SecretAbilities.mark(MyAbilities.CLAW_STRIKE, MyAbilities.CLAW_FLURRY);
        // --8<-- [end:secret]
    }
}
