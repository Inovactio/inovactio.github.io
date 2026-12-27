package com.example.mymod;

import com.inovactio.akumalib.api.abilities.ConditionalStatPassiveAbility;
import com.inovactio.akumalib.api.races.AkumaRaces;
import java.util.UUID;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraftforge.registries.RegistryObject;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCategory;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityType;

// --8<-- [start:main]
public class LongStridePassive extends ConditionalStatPassiveAbility {

    public static final RegistryObject<AbilityCore<LongStridePassive>>
            INSTANCE = MyContent.REGISTRY.registerAbility(
                    "long_stride", "Long Stride", (id, name) ->
                    new AbilityCore.Builder<>(id, name, AbilityCategory.RACIAL,
                            AbilityType.PASSIVE, LongStridePassive::new)
                            // who has it
                            .setUnlockCheck(user ->
                                    AkumaRaces.is(user, MyRaces.LONGLEG.get()))
                            .build("mymod"));

    private static final UUID SPEED =
            UUID.fromString("2f0c5a3d-8d1b-4c55-9a7e-61b7c2f4e9a0");

    public LongStridePassive(AbilityCore<LongStridePassive> core) {
        super(core);
        this.addStatBonus(StatBonus.of(Attributes.MOVEMENT_SPEED, SPEED, "Long Stride",
                0.15, AttributeModifier.Operation.MULTIPLY_BASE));
    }

    /** 1: all the time. */
    @Override
    protected int getCurrentTier(LivingEntity entity) {
        return 1;
    }
}
// --8<-- [end:main]
