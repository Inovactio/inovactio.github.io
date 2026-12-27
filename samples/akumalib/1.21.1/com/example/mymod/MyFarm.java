package com.example.mymod;

import com.inovactio.akumalib.api.gathering.HangingFruitBlock;
import com.inovactio.akumalib.api.gathering.ProfessionCropBlock;
import com.inovactio.akumalib.api.gathering.ProfessionSeedsItem;
import com.inovactio.akumalib.api.professions.ProfessionDrops;
import java.util.List;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredHolder;

public class MyFarm {

    // --8<-- [start:fruit]
    public static final DeferredHolder<Block, HangingFruitBlock> RED_FRUIT =
            MyContent.REGISTRY.registerBlock("Red Fruit", () -> new HangingFruitBlock(
                    BlockBehaviour.Properties.of().noCollission().randomTicks().instabreak(),
                    () -> Items.APPLE, MyProfessions.FISHER,
                    4,         // the XP of a fruit
                    0.2F));    // how often it grows
    // --8<-- [end:fruit]

    // --8<-- [start:crop]
    public static final DeferredHolder<Block, ProfessionCropBlock> CROP =
            MyContent.REGISTRY.registerBlockOnly("Bitter Grass",
                    () -> new ProfessionCropBlock(
                    BlockBehaviour.Properties.ofFullCopy(Blocks.WHEAT),
                    () -> MyFarm.SEEDS.get(), () -> Items.WHEAT, MyProfessions.FISHER, 6));

    /** Only a fisher of level 10 sows it. */
    public static final DeferredHolder<Item, ProfessionSeedsItem> SEEDS =
            MyContent.REGISTRY.registerItem("Bitter Grass Seeds",
                    () -> new ProfessionSeedsItem(
                    CROP.get(), new Item.Properties(), MyProfessions.FISHER, 10));
    // --8<-- [end:crop]

    static void drops(List<ItemStack> rocks) {
        // --8<-- [start:drops]
        // once, in your mod's constructor
        ResourceLocation mining = ResourceLocation.fromNamespaceAndPath("mymod", "mining");
        ProfessionDrops.registerCategory(new ProfessionDrops.Category(mining,
                MyProfessions.FISHER.getId(), "mymod.drops.mining",
                () -> new ItemStack(Items.IRON_PICKAXE),
                () -> List.of(new ItemStack(Items.IRON_PICKAXE))));

        ProfessionDrops.register((server, out) -> out.accept(new ProfessionDrops.Drop(
                mining, rocks,
                // 1 to 2 of them, half of the time, from level 1, for 5 XP
                List.of(new ProfessionDrops.Output(
                        new ItemStack(Items.FLINT), 1, 2, 0.5F, 1, 5L)),
                1, 5L, List.of())));
        // --8<-- [end:drops]
    }
}
