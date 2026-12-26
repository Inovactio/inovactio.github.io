package com.example.mymod;

import com.inovactio.akumalib.api.abilities.MatterGiantAbility;
import net.minecraft.network.chat.Component;

// --8<-- [start:main]
public enum StoneSize implements MatterGiantAbility.Size {
    GIANT("Stone Giant", 2.5F, 80.0F, 20.0F, 0.15F),
    COLOSSUS("Stone Colossus", 5.0F, 200.0F, 35.0F, 0.35F);

    private final Component name;
    private final float scale, body, punch, speed;

    StoneSize(String name, float scale, float body, float punch, float speed) {
        this.name = Component.literal(name);
        this.scale = scale;
        this.body = body;
        this.punch = punch;
        this.speed = speed;
    }

    @Override public Component displayName() { return this.name; }
    /** Times a man: the size you give its form. */
    @Override public float scale() { return this.scale; }
    /** How much stone the whole body is: the damage it can take. */
    @Override public float body() { return this.body; }
    @Override public float punch() { return this.punch; }
    /** The share of the walk it loses. */
    @Override public float speed() { return this.speed; }
}
// --8<-- [end:main]
