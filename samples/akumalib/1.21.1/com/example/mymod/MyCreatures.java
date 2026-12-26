package com.example.mymod;

import com.inovactio.akumalib.api.traps.TrapBlock;
import com.inovactio.akumalib.util.AkumaRegistry;
import java.util.function.Supplier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.registries.DeferredHolder;

public class MyCreatures {

    // --8<-- [start:type]
    public static final Supplier<EntityType<HerculesBeetle>> HERCULES_BEETLE =
            MyContent.REGISTRY.registerEntityType("Hercules Beetle",
                    () -> AkumaRegistry.<HerculesBeetle>createMobType(
                                    HerculesBeetle::new, MobCategory.AMBIENT)
                            .sized(0.4F, 0.3F)
                            .build("mymod:hercules_beetle"));
    // --8<-- [end:type]

    // --8<-- [start:egg]
    public static final DeferredHolder<Item, DeferredSpawnEggItem> BEETLE_EGG =
            MyContent.REGISTRY.registerSpawnEggItem("Hercules Beetle",
                    () -> new DeferredSpawnEggItem(HERCULES_BEETLE, 0x4A3A1C, 0xD8C49A,
                            new Item.Properties()));
    // --8<-- [end:egg]

    // --8<-- [start:trap]
    public static final DeferredHolder<Block, TrapBlock> TRAP =
            MyContent.REGISTRY.registerBlock("Trap", () -> new TrapBlock(
                    BlockBehaviour.Properties.of().strength(0.5F).noOcclusion(),
                    2400, 6000,    // it waits 2 to 5 minutes
                    true));        // gone once its catch is taken
    // --8<-- [end:trap]

    public static void init() {
    }
}
