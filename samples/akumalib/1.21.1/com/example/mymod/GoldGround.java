package com.example.mymod;

import com.inovactio.akumalib.api.common.DrawnGround;
import com.inovactio.akumalib.api.renderers.DrawnGrounds;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.world.entity.Entity;

/** The ground turned to gold round an entity, in the entity's renderer. */
public class GoldGround {

    private final Map<Entity, DrawnGround> grounds = new WeakHashMap<>();

    // --8<-- [start:ground]
    void draw(Entity land, float reach) {
        DrawnGround ground = this.grounds.computeIfAbsent(land,
                e -> DrawnGround.disc(e.blockPosition(), 24.0F, 12, 8, 3));
        ground.follow(land.level(), reach, land.tickCount);    // once a frame

        for (DrawnGround.Cell cell : DrawnGrounds.seen(ground, reach)) {
            for (DrawnGround.Top top : cell.tops()) {         // the floors
                if (ground.far(top.x(), top.z()) <= reach) {
                    this.drawTop(top);
                }
            }
            for (DrawnGround.Side side : cell.sides()) {      // the sides of the steps
                if (ground.far(side.x(), side.z()) <= reach) {
                    this.drawSide(side);
                }
            }
        }
    }
    // --8<-- [end:ground]

    private void drawTop(DrawnGround.Top top) { }
    private void drawSide(DrawnGround.Side side) { }
}
