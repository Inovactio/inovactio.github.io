package com.example.mymod;

import com.inovactio.akumalib.api.abilities.MatterGiantAbility;
import com.inovactio.akumalib.util.MorphStats;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.morph.MorphInfo;

// --8<-- [start:main]
public class StoneGiantAbility extends MatterGiantAbility<StoneSize> {

    public StoneGiantAbility(AbilityCore<StoneGiantAbility> core) {
        super(core, StoneSize.class);
        // the stats of the smallest size
        MorphStats.on(this.statsComponent, MyPoints.BEAST, "Stone Giant")
                .punch(StoneSize.GIANT.punch())
                .armor(8);
    }

    /** The form of each size. */
    @Override
    protected MorphInfo morphOf(StoneSize size) {
        return size == StoneSize.GIANT
                ? MyMorphs.STONE_GIANT.get() : MyMorphs.STONE_COLOSSUS.get();
    }

    /** What breaks off the body. */
    @Override
    protected BlockState matterBlock() {
        return Blocks.STONE.defaultBlockState();
    }

    /** Does this ground mend the body? */
    @Override
    protected boolean groundProvides(LivingEntity entity) {
        return entity.getBlockStateOn().is(BlockTags.BASE_STONE_OVERWORLD);
    }

    /** How much grows back, every 10 ticks. */
    @Override
    protected float regrow(StoneSize size) {
        return size.body() / 128.0F;
    }

    @Override
    protected SoundEvent raiseSound() {
        return SoundEvents.DEEPSLATE_BREAK;
    }

    @Override
    protected SoundEvent breakSound() {
        return SoundEvents.STONE_BREAK;
    }

    @Override
    protected ResourceLocation sizeBonusId() {
        return ResourceLocation.fromNamespaceAndPath("mymod", "stone_size");
    }

    @Override
    protected String sizeBonusName() {
        return "Stone size";
    }
}
// --8<-- [end:main]
