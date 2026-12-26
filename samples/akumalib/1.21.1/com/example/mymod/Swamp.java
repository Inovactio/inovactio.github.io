package com.example.mymod;

import com.inovactio.akumalib.api.abilities.LogiaTerrainLand;
import com.inovactio.akumalib.api.abilities.LogiaTerrainSpread;
import com.inovactio.akumalib.api.abilities.LogiaTerrainTiers;
import com.inovactio.akumalib.util.AkumaSize;
import com.inovactio.akumalib.util.NaturalTrees;
import com.inovactio.akumalib.worldgen.AkumaBiomes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

// --8<-- [start:main]
public class Swamp extends LogiaTerrainSpread {

    public Swamp() {
        // the slopes and the cliffs too, not only the top
        this.shell = true;
        // 3 seconds from tier 1 to 2, 10 seconds from 2 to 3
        this.waits = new int[] {60, 200};
    }

    @Override
    protected LogiaTerrainLand land(
            LivingEntity user, ServerLevel level, boolean temporary) {
        LogiaTerrainTiers saved =
                temporary ? null : LogiaTerrainTiers.saved(level, "mymod_swamp");
        LogiaTerrainTiers tiers = LogiaTerrainTiers.over(saved);
        return new LogiaTerrainLand(
                user, level, temporary, saved, tiers, this.down, this.up);
    }

    /** How far it goes, in blocks. */
    @Override
    public double radius(LivingEntity user) {
        return AkumaSize.reachOf(user, SwampAbility.INSTANCE.get(), 48.0);
    }

    /** Is this block already of the swamp? */
    @Override
    protected boolean owns(BlockState state) {
        return state.is(Blocks.MUD) || state.is(Blocks.PACKED_MUD);
    }

    /** What each block becomes. `null` leaves it. */
    @Override
    protected BlockState turns(
            LivingEntity user, ServerLevel level, BlockPos at, BlockState now, int tier,
            Face face) {
        return (face == Face.TOP ? Blocks.MUD : Blocks.PACKED_MUD).defaultBlockState();
    }

    /** Each tree of the land, once: here it loses its leaves. */
    @Override
    protected void tree(LivingEntity user, ServerLevel level, NaturalTrees.Tree tree) {
        tree.leaves().forEach(
                leaf -> this.turnTo(user, leaf, Blocks.AIR.defaultBlockState()));
    }

    /** Something to add on a column when it takes a tier: a plant, a pool. */
    @Override
    protected void grow(
            LivingEntity user, ServerLevel level, int x, int z, BlockPos ground,
            int tier) {
        if (tier == 3 && level.random.nextInt(40) == 0) {
            this.place(user, ground.above(), Blocks.MANGROVE_ROOTS.defaultBlockState());
        }
    }

    @Override
    protected Holder<Biome> biome() {
        return AkumaBiomes.holder(this.land().level(), Biomes.SWAMP);
    }
}
// --8<-- [end:main]
