package com.example.mymod;

import com.inovactio.akumalib.api.events.combat.LivingAttackEvent;
import com.inovactio.akumalib.util.HealthLost;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;

public class DamageEvents {

    // --8<-- [start:lost]
    @SubscribeEvent
    public static void onStruck(LivingDamageEvent.Post event) {
        float lost = HealthLost.of(event);     // the health, after armour, protection and Haki
        float felt = HealthLost.felt(event);   // the same, golden hearts counted
    }
    // --8<-- [end:lost]

    static LivingEntity puppetOf(Player player) { return null; }

    // --8<-- [start:struck]
    @SubscribeEvent
    public static void onBlow(LivingAttackEvent event) {
        if (event.getEntity() instanceof Player player && puppetOf(player) != null) {
            event.setCanceled(true);
            puppetOf(player).hurt(event.getSource(), event.getAmount());    // the blow as struck
        }
    }
    // --8<-- [end:struck]
}
