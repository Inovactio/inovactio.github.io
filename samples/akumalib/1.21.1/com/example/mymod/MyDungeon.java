package com.example.mymod;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

// --8<-- [start:main]
public class MyDungeon {

    public static final ResourceKey<Level> LEVEL =
            ResourceKey.create(Registries.DIMENSION,
            ResourceLocation.fromNamespaceAndPath("mymod", "dungeon"));

    static BlockState stateAt(BlockPos pos) { return Blocks.AIR.defaultBlockState(); }
    static String towerAt(BlockPos pos) { return null; }
}
// --8<-- [end:main]
