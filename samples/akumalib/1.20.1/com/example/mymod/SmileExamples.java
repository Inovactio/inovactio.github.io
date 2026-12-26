package com.example.mymod;

import com.inovactio.akumalib.api.smile.SmileForm;
import com.inovactio.akumalib.api.smile.SmileForms;
import com.inovactio.akumalib.api.smile.Smiles;
import java.util.Optional;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import xyz.pixelatedw.mineminenomi.init.ModFruits;

public class SmileExamples {

    static void make(Player player, LivingEntity target, RandomSource random) {
        // --8<-- [start:make]
        // what a syringe takes from a Zoan user, empty from anybody else
        Optional<ResourceLocation> zoan = Smiles.sample(target);

        zoan.ifPresent(id -> player.getInventory().add(Smiles.make(id, random)));
        // --8<-- [end:make]
    }

    static void failure() {
        // --8<-- [start:failure]
        SmileForms.declare(ModFruits.USHI_USHI_NO_MI_BISON, SmileForm.of(MyMorphs.HYBRID)
                .abilities(MyAbilities.CLAW_STRIKE, MyAbilities.CLAW_FLURRY)
                .stat(() -> Attributes.ARMOR, 4.0, AttributeModifier.Operation.ADDITION)
                .stat(() -> Attributes.MOVEMENT_SPEED, -0.01, AttributeModifier.Operation.ADDITION)
                .weight(3));    // drawn 3 times as often as a form of weight 1
        // --8<-- [end:failure]
    }
}
