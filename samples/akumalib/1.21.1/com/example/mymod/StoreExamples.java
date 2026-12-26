package com.example.mymod;

import com.inovactio.akumalib.api.common.ScreenMarkers;
import com.inovactio.akumalib.util.AmmoSources;
import com.inovactio.akumalib.util.PersonalFurnace;
import com.inovactio.akumalib.util.PlayerStore;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.item.ItemStack;
import xyz.pixelatedw.mineminenomi.items.AkumaNoMiItem;

public class StoreExamples {

    // --8<-- [start:store]
    /** 54 slots that follow the player, even through death. It hands Devil Fruits back. */
    public static final PlayerStore SWAMP = new PlayerStore("mymod:swamp", 54)
            .refusing(stack -> stack.getItem() instanceof AkumaNoMiItem);

    static void open(Player player) {
        player.openMenu(new SimpleMenuProvider(
                (id, inventory, viewer) -> ChestMenu.sixRows(id, inventory, SWAMP.of(player)),
                Component.translatable("ability.mymod.swamp")));
    }
    // --8<-- [end:store]

    static void ammo() {
        // --8<-- [start:ammo]
        // once: guns and bows also look into the swamp
        AmmoSources.register(new AmmoSources.Source() {
            @Override
            public List<ItemStack> stacks(Player player) {
                if (player.level().isClientSide()) {
                    return MySupport.lastToldBy(player);    // what your server last sent
                }
                List<ItemStack> found = new ArrayList<>();
                SimpleContainer swamp = SWAMP.of(player);
                for (int slot = 0; slot < swamp.getContainerSize(); slot++) {
                    found.add(swamp.getItem(slot));
                }
                return found;
            }

            @Override
            public void changed(Player player) {
                SWAMP.of(player).setChanged();
            }
        });
        // --8<-- [end:ammo]
    }

    // --8<-- [start:furnace]
    public static final PersonalFurnace OVEN =
            new PersonalFurnace("mymod:oven", player -> MySupport.hasFruit(player));

    static void cook(ServerPlayer player) {
        OVEN.open(player, Component.translatable("ability.mymod.oven"));
    }
    // --8<-- [end:furnace]

    static void radar(ServerPlayer player, LivingEntity target) {
        // --8<-- [start:markers]
        ScreenMarkers.show(player, ResourceLocation.fromNamespaceAndPath("mymod", "radar"),
                List.of(new ScreenMarkers.Marker("Target", target.position(), 0xFFF3C94C)), 300);
        // --8<-- [end:markers]
    }
}
