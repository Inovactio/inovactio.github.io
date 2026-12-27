package com.example.mymod;

import com.inovactio.akumalib.api.races.AkumaTraits;
import java.util.Optional;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class TraitExamples {

    private static final ResourceLocation STEEL_SKIN =
            ResourceLocation.fromNamespaceAndPath("mymod", "steel_skin");

    static void setup() {
        // --8<-- [start:register]
        // once, in the common setup
        AkumaTraits.register(AkumaTraits.Trait.of(STEEL_SKIN)
                .tier(2)
                .stat(Attributes.ARMOR, 4.0D, AttributeModifier.Operation.ADD_VALUE)
                .size(1.1D)
                // whose blood carries it: for your syringe
                .source(body -> body.getType() == EntityType.IRON_GOLEM)
                // a race that has it already
                .nativeTo(MyRaces.LONGLEG.getId()));
        // --8<-- [end:register]
    }

    static void graft(LivingEntity target) {
        // --8<-- [start:graft]
        // on the server. Empty: it worked. Otherwise, why not
        Optional<AkumaTraits.Refusal> refusal = AkumaTraits.graft(target, STEEL_SKIN);

        if (AkumaTraits.has(target, STEEL_SKIN)) {
            AkumaTraits.remove(target, STEEL_SKIN);
        }
        // --8<-- [end:graft]
    }

    static float heal(LivingEntity body) {
        // --8<-- [start:strength]
        // 1 while the body bears its traits well, less when it has too many
        return 2.0F * (float) AkumaTraits.strength(body);
        // --8<-- [end:strength]
    }
}
