package com.example.mymod;

import com.inovactio.akumalib.api.worlds.SpawnPostBlockEntity;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.property.Properties;

public class GuardPostBlock extends BaseEntityBlock {

    public GuardPostBlock(Properties properties) {
        super(properties);
    }

    // --8<-- [start:main]
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new GuardPost(pos, state);
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(
            Level level, BlockState state, BlockEntityType<T> type) {
        return level.isClientSide() ? null
                : createTickerHelper(type, GuardPost.TYPE.get(), SpawnPostBlockEntity::tick);
    }
    // --8<-- [end:main]
    //N
    @Override
    protected MapCodec<GuardPostBlock> codec() {
        return simpleCodec(GuardPostBlock::new);
    }
}
