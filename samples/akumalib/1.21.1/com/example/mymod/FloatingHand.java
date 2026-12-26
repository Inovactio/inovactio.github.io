package com.example.mymod;

import com.inovactio.akumalib.api.common.LineHandEvent;
import net.minecraft.client.Camera;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.SubscribeEvent;

public class FloatingHand {

    // --8<-- [start:hand]
    @SubscribeEvent
    public static void onLineHand(LineHandEvent event) {
        Camera camera = event.getCamera();
        boolean firstPerson = event.getEntity() == camera.getEntity() && !camera.isDetached();
        ItemStack held = event.getEntity().getItemInHand(event.getHand());
        if (!firstPerson && held.is(Items.FISHING_ROD)) {
            // the tip of the rod
            event.setPosition(event.getPosition().add(0.0, 0.8, 0.0));
        }
    }
    // --8<-- [end:hand]
}
