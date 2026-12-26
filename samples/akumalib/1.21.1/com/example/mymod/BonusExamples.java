package com.example.mymod;

import com.inovactio.akumalib.util.AttributeBonusHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class BonusExamples {

    private static final ResourceLocation SPEED = ResourceLocation.fromNamespaceAndPath("mymod", "storm_speed");

    static void kept(LivingEntity entity, boolean storm) {
        // --8<-- [start:kept]
        // each tick
        if (storm) {
            AttributeBonusHelper.add(entity, Attributes.MOVEMENT_SPEED, SPEED, "Storm Speed",
                    0.2, AttributeModifier.Operation.ADD_MULTIPLIED_BASE);
        } else {
            AttributeBonusHelper.remove(entity, Attributes.MOVEMENT_SPEED, SPEED);
        }
        // --8<-- [end:kept]
    }

    static void running(LivingEntity entity, boolean running) {
        // --8<-- [start:transient]
        AttributeBonusHelper.setTransient(entity, Attributes.MOVEMENT_SPEED, SPEED, "Storm Speed",
                running ? 0.4 : 0.0, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
        // --8<-- [end:transient]
    }
}
