package com.example.mymod;

import com.inovactio.akumalib.api.entities.creatures.CatchableCreature;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.property.Properties;

public class NetItem extends Item {

    public NetItem(Properties properties) {
        super(properties);
    }

    // --8<-- [start:main]
    @Override
    public InteractionResult interactLivingEntity(
            ItemStack net, Player player, LivingEntity target, InteractionHand hand) {
        if (!(target instanceof CatchableCreature creature)) {
            return InteractionResult.PASS;
        }
        if (player instanceof ServerPlayer server && creature.capture(server, net)) {
            net.hurtAndBreak(1, player, user -> user.broadcastBreakEvent(hand));
        }
        return InteractionResult.sidedSuccess(player.level().isClientSide());
    }
    // --8<-- [end:main]
}
