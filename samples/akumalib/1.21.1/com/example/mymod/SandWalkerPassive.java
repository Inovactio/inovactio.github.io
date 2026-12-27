package com.example.mymod;

import com.inovactio.akumalib.api.abilities.ConditionalStatPassiveAbility;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.registries.DeferredHolder;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCategory;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityType;
import xyz.pixelatedw.mineminenomi.init.ModAttributes;

// --8<-- [start:main]
public class SandWalkerPassive extends ConditionalStatPassiveAbility {

    public static final DeferredHolder<AbilityCore<?>, AbilityCore<SandWalkerPassive>>
            INSTANCE = MyContent.REGISTRY.registerAbility(
                    "sand_walker", "Sand Walker", (id, name) ->
                    new AbilityCore.Builder<>(id, name, AbilityCategory.DEVIL_FRUITS,
                            AbilityType.PASSIVE, SandWalkerPassive::new)
                            .build("mymod"));

    private static final ResourceLocation SPEED = id("sand_speed");
    private static final ResourceLocation PUNCH = id("sand_punch");
    //N
    private static ResourceLocation id(String name) {
        return ResourceLocation.fromNamespaceAndPath("mymod", name);
    }

    public SandWalkerPassive(AbilityCore<SandWalkerPassive> core) {
        super(core);
        this.addStatBonus(StatBonus.of(Attributes.MOVEMENT_SPEED, SPEED, "Sand Speed",
                0.2, AttributeModifier.Operation.ADD_MULTIPLIED_BASE));
        this.addStatBonus(StatBonus.of(ModAttributes.PUNCH_DAMAGE, PUNCH, "Sand Strength",
                4.0, AttributeModifier.Operation.ADD_VALUE).fromTier(2).unscaled());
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
