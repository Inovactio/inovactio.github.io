package com.example.mymod;

import com.inovactio.akumalib.api.common.BodyPieces;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;

public class CutExamples {

    static final ResourceLocation CUT = ResourceLocation.fromNamespaceAndPath("mymod", "cut");

    static void cut(LivingEntity target) {
        // --8<-- [start:cut]
        // cut at the waist for 2 seconds: the legs slide half a block to the right
        BodyPieces.Look look = BodyPieces.Look.of(0xFF5FC8FF)    // the colour of the cut
                .with(BodyPieces.Piece.LOWER, BodyPieces.Placement.at(0.5F, 0.0F, 0.0F));
        BodyPieces.set(target, CUT, look, 40);

        BodyPieces.clear(target, CUT);    // sooner
        // --8<-- [end:cut]
    }

    static void window(LivingEntity target) {
        // --8<-- [start:window]
        // from 1 pixel to its right, 2 down from the neck: 4 wide, 4 high, 3 deep, edged with light
        BodyPieces.Window hole =
                new BodyPieces.Window(-1.0F, 2.0F, 4.0F, 4.0F, 3.0F, 0xFF5FC8FF, 0xC0AADCFF);
        BodyPieces.set(target, CUT, BodyPieces.Look.of(hole), Integer.MAX_VALUE);
        // --8<-- [end:window]
    }
}
