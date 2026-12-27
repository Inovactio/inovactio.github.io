package com.example.mymod;

import com.inovactio.akumalib.util.AkumaRegistry;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredHolder;
import xyz.pixelatedw.mineminenomi.api.enums.FruitType;
import xyz.pixelatedw.mineminenomi.items.AkumaNoMiItem;

public class MyContent {

    public static final AkumaRegistry REGISTRY = new AkumaRegistry(MyMod.MODID);

    // its id is its name: my_my_no_mi. The 1 is its tier: wooden box.
    // a second ability goes after the first one: GroundSlamAbility.INSTANCE, MyDash.INSTANCE
    public static final DeferredHolder<Item, AkumaNoMiItem> MY_MY_NO_MI =
            REGISTRY.registerFruitItem("My My no Mi", () -> new AkumaNoMiItem(
                    1, FruitType.PARAMECIA, GroundSlamAbility.INSTANCE));

    /** One line per ability: it is then registered in time. */
    public static void init() {
        load(GroundSlamAbility.INSTANCE);
    }

    private static void load(Object holder) {
    }
}
