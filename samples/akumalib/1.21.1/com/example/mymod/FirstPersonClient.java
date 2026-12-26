package com.example.mymod;

import com.inovactio.akumalib.client.HiddenArmour;
import com.inovactio.akumalib.client.SkinSwaps;
import com.inovactio.akumalib.client.firstperson.ArmGestures;
import java.util.Map;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public class FirstPersonClient {

    static ResourceLocation furSkin(Player player) { return null; }
    static boolean chestOpen(LivingEntity entity) { return false; }

    static void gestures() {
        // --8<-- [start:gestures]
        // in your client setup: the gesture plays with the pose of the body
        ArmGestures.register(new ArmGestures<>(Map.of(MyAnimations.REACH_OUT, MyGesture.PUNCH)));
        // --8<-- [end:gestures]
    }

    static void skin() {
        // --8<-- [start:skin]
        // in your client setup: a whole player skin, or null for the player's own
        SkinSwaps.register(SkinSwaps.FORM, player ->
                MyMorphs.HYBRID.get().isActive(player) ? furSkin(player) : null);
        // --8<-- [end:skin]
    }

    static void armour() {
        // --8<-- [start:armour]
        HiddenArmour.register((entity, slot) -> slot == EquipmentSlot.CHEST && chestOpen(entity));
        // --8<-- [end:armour]
    }
}
