package com.example.mymod;

import com.inovactio.akumalib.api.outfits.OutfitItem;
import com.inovactio.akumalib.api.outfits.OutfitPiece;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredHolder;

public class MyOutfits {

    // --8<-- [start:main]
    /** One layer, cream until it is dyed. Players may dye it. */
    private static final OutfitPiece SHIRT_PIECE = new OutfitPiece(
            "sky_shirt", ArmorItem.Type.CHESTPLATE, new int[] {0xEDE3C8}, true, false);

    public static final DeferredHolder<Item, OutfitItem> SHIRT =
            MyContent.REGISTRY.registerItem(
            "Sky Shirt", () -> new OutfitItem("mymod", SHIRT_PIECE));
    // --8<-- [end:main]
}
