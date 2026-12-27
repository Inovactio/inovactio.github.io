package com.example.mymod;

import com.inovactio.akumalib.api.abilities.ConditionalStatPassiveAbility;
import java.util.UUID;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.registries.RegistryObject;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCategory;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityType;
import xyz.pixelatedw.mineminenomi.init.ModAttributes;

// --8<-- [start:main]
public class SandWalkerPassive extends ConditionalStatPassiveAbility {

    public static final RegistryObject<AbilityCore<SandWalkerPassive>>
            INSTANCE = MyContent.REGISTRY.registerAbility(
                    "sand_walker", "Sand Walker", (id, name) ->
                    new AbilityCore.Builder<>(id, name, AbilityCategory.DEVIL_FRUITS,
                            AbilityType.PASSIVE, SandWalkerPassive::new)
                            .build("mymod"));

    private static final UUID SPEED =
            UUID.fromString("7a2b2c0e-5b1e-4a39-9a55-0d1f6a0c2f11");
    private static final UUID PUNCH =
            UUID.fromString("c1d5f1f4-3c57-4f0b-8a5d-6f0a3e9b7d22");

    public SandWalkerPassive(AbilityCore<SandWalkerPassive> core) {
        super(core);
        this.addStatBonus(StatBonus.of(Attributes.MOVEMENT_SPEED, SPEED, "Sand Speed",
                0.2, AttributeModifier.Operation.MULTIPLY_BASE));
        this.addStatBonus(StatBonus.of(ModAttributes.PUNCH_DAMAGE, PUNCH, "Sand Strength",
                4.0, AttributeModifier.Operation.ADDITION).fromTier(2).unscaled());
    }

    @Override
    protected int getMaxTier() {
        return 2;
    }

    /** 0: no bonus. 1: half of it. 2: all of it. */
    @Override
    protected int getCurrentTier(LivingEntity entity) {
        BlockState ground = entity.level().getBlockState(entity.blockPosition().below());
        if (ground.is(Blocks.RED_SAND)) return 2;
        return ground.is(BlockTags.SAND) ? 1 : 0;
    }
}
// --8<-- [end:main]
