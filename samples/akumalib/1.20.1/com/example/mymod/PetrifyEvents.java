package com.example.mymod;

import com.inovactio.akumalib.api.abilities.components.BlockTriggerComponent;
import com.inovactio.akumalib.init.AkumaAbilityKeys;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import xyz.pixelatedw.mineminenomi.data.entity.ability.AbilityCapability;

public class PetrifyEvents {

    // --8<-- [start:clicks]
    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        Player player = event.getEntity();
        if (event.getLevel().isClientSide() || event.getHand() != InteractionHand.MAIN_HAND) return;
        PetrifyAbility petrify = AbilityCapability.getEquippedAbility(player, MyAbilities.PETRIFY.get());
        if (petrify == null || !petrify.isActive()) return;

        event.setCanceled(true);    // a chest stays closed
        petrify.getComponent(AkumaAbilityKeys.BLOCK_TRIGGER).ifPresent(clicks -> {
            BlockTriggerComponent.HitResult hit = clicks.tryHit(player, event.getPos(), event.getLevel());
            if (hit == BlockTriggerComponent.HitResult.HIT) {
                clicks.onHit(player, event.getPos(), event.getLevel());
            }
        });
    }
    // --8<-- [end:clicks]
}
