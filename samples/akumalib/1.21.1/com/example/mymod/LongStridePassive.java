package com.example.mymod;

import com.inovactio.akumalib.api.abilities.ConditionalStatPassiveAbility;
import com.inovactio.akumalib.api.races.AkumaRaces;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.neoforged.neoforge.registries.DeferredHolder;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCategory;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityType;

// --8<-- [start:main]
public class LongStridePassive extends ConditionalStatPassiveAbility {

    public static final DeferredHolder<AbilityCore<?>, AbilityCore<LongStridePassive>>
            INSTANCE = MyContent.REGISTRY.registerAbility(
                    "long_stride", "Long Stride", (id, name) ->
                    new AbilityCore.Builder<>(id, name, AbilityCategory.RACIAL,
                            AbilityType.PASSIVE, LongStridePassive::new)
                            // who has it
                            .setUnlockCheck(user ->
                                    AkumaRaces.is(user, MyRaces.LONGLEG.get()))
                            .build("mymod"));

    private static final ResourceLocation SPEED =
            ResourceLocation.fromNamespaceAndPath("mymod", "long_stride");

    public LongStridePassive(AbilityCore<LongStridePassive> core) {
        super(core);
        this.addStatBonus(StatBonus.of(Attributes.MOVEMENT_SPEED, SPEED, "Long Stride",
                0.15, AttributeModifier.Operation.ADD_MULTIPLIED_BASE));
    }

    /** 1: all the time. */
    @Override
    protected int getCurrentTier(LivingEntity entity) {
        return 1;
    }
}
// --8<-- [end:main]
