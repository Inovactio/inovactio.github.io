package com.example.mymod;

import com.inovactio.akumalib.client.firstperson.ArmGesture;

// --8<-- [start:main]
/** The arms as the player sees them. A key: tick, turn on x, y, z, then push on x, y, z. */
public enum MyGesture implements ArmGesture {
    PUNCH(8, new float[][] {
            {0, 0, 0, 0, 0, 0, 0},
            {3, -1.5F, 0.2F, 0, 0, 0.1F, 0},
            {8, 0, 0, 0, 0, 0, 0}});

    private final int ticks;
    private final float[][] keys;

    MyGesture(int ticks, float[][] keys) {
        this.ticks = ticks;
        this.keys = keys;
    }

    @Override public int ticks() { return this.ticks; }
    /** The hand that strikes. */
    @Override public float[][] right() { return this.keys; }
    /** `null`: the other arm is not drawn. */
    @Override public float[][] left() { return null; }
}
// --8<-- [end:main]
