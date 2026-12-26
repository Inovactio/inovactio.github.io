package com.example.mymod;

import com.inovactio.akumalib.util.AttributeBonusHelper;
import java.util.UUID;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class BonusExamples {

    private static final UUID SPEED = UUID.fromString("0b0f7f7e-0f35-4f3a-8a0e-9a5f3f1b4c33");

    static void kept(LivingEntity entity, boolean storm) {
        // --8<-- [start:kept]
        // each tick
        if (storm) {
            AttributeBonusHelper.add(entity, Attributes.MOVEMENT_SPEED, SPEED, "Storm Speed",
                    0.2, AttributeModifier.Operation.MULTIPLY_BASE);
        } else {
            AttributeBonusHelper.remove(entity, Attributes.MOVEMENT_SPEED, SPEED);
        }
        // --8<-- [end:kept]
    }

    static void running(LivingEntity entity, boolean running) {
        // --8<-- [start:transient]
        AttributeBonusHelper.setTransient(entity, Attributes.MOVEMENT_SPEED, SPEED, "Storm Speed",
                running ? 0.4 : 0.0, AttributeModifier.Operation.MULTIPLY_TOTAL);
        // --8<-- [end:transient]
    }
}
