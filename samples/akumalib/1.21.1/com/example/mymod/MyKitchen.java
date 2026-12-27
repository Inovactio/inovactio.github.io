package com.example.mymod;

import com.inovactio.akumalib.api.workstations.ProfessionCraftEvent;
import com.inovactio.akumalib.api.workstations.ProfessionRecipe;
import com.inovactio.akumalib.api.workstations.WorkstationBlock;
import java.util.function.Supplier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredHolder;

public class MyKitchen {

    // --8<-- [start:main]
    public static final DeferredHolder<RecipeType<?>, RecipeType<ProfessionRecipe>> COOKING =
            MyContent.REGISTRY.registerRecipeType("cooking");

    public static final Supplier<ProfessionRecipe.Serializer> COOKING_FILES =
            MyContent.REGISTRY.registerRecipeSerializer("cooking",
                    () -> new ProfessionRecipe.Serializer(COOKING));

    public static final DeferredHolder<Block, WorkstationBlock> KITCHEN =
            MyContent.REGISTRY.registerBlock("Kitchen", () -> new WorkstationBlock(
                    BlockBehaviour.Properties.ofFullCopy(Blocks.CRAFTING_TABLE),
                    MyProfessions.COOK, COOKING));
    // --8<-- [end:main]

    // --8<-- [start:craft]
    /** Your listener, on the game's bus: before the ingredients are taken. */
    static void onCraft(ProfessionCraftEvent event) {
        // it comes for every workstation: check yours
        if (event.getWorkstation() == KITCHEN.get()
                && event.getEntity().getRandom().nextFloat() < 0.1F) {
            ItemStack more = event.getOutput().copy();
            more.grow(1);
            event.setOutput(more);
        }
    }
    // --8<-- [end:craft]
}
