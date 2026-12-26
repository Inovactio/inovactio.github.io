package com.example.mymod;

import com.inovactio.akumalib.api.abilities.TimedSizeFormAbility;
import net.minecraft.network.chat.Component;

// --8<-- [start:main]
public enum MechSize implements TimedSizeFormAbility.Size {
    FIGHTER("Mech", 600, 1200.0F),
    COLOSSUS("Colossus", 300, 2400.0F);

    private final Component name;
    private final int hold;
    private final float cooldown;

    MechSize(String name, int hold, float cooldown) {
        this.name = Component.literal(name);
        this.hold = hold;
        this.cooldown = cooldown;
    }

    @Override public Component displayName() { return this.name; }
    @Override public int hold() { return this.hold; }
    @Override public float cooldown() { return this.cooldown; }
}
// --8<-- [end:main]
