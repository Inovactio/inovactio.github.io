package com.example.mymod;

import com.inovactio.akumalib.api.races.AkumaTraits;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class MomentExample {

    static void register(ResourceLocation id) {
        // --8<-- [start:main]
        // 2 more damage with an empty hand: asked every 10 ticks
        AkumaTraits.register(AkumaTraits.Trait.of(id)
                .moment(Attributes.ATTACK_DAMAGE, 2.0D, AttributeModifier.Operation.ADD_VALUE,
                        body -> body.getMainHandItem().isEmpty() ? 1.0D : 0.0D));
        // --8<-- [end:main]
    }
}
