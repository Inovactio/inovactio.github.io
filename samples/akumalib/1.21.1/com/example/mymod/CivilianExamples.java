package com.example.mymod;

import com.inovactio.akumalib.api.factions.Arrests;
import com.inovactio.akumalib.api.factions.CivilianFaction;
import com.inovactio.akumalib.api.factions.CivilianReturn;
import com.inovactio.akumalib.api.factions.MarineRecruiter;
import com.inovactio.akumalib.api.factions.Prisons;
import java.util.List;
import java.util.Set;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import xyz.pixelatedw.mineminenomi.init.ModFactions;

public class CivilianExamples {

    static void theft(ServerPlayer player, ItemStack stack) {
        // --8<-- [start:theft]
        // on the server: one call for one theft, in a chest of yours
        CivilianFaction.stole(player, stack);
        // --8<-- [end:theft]
    }

    static void setup() {
        // --8<-- [start:exempt]
        // once, in the common setup: a blow in your arena is no crime
        CivilianFaction.exempt((player, target) ->
                player.level().dimension() == MyDungeon.LEVEL);
        // --8<-- [end:exempt]

        // --8<-- [start:arrest]
        // a pirate beaten by a Marine player, or by one of your Marines, goes to prison
        Arrests.register(new Arrests.Rule(
                Set.of(ModFactions.PIRATE.get()),
                Set.of(ModFactions.MARINE.get()),
                TagKey.create(Registries.ENTITY_TYPE,
                        ResourceLocation.fromNamespaceAndPath("mymod", "arresting_marines"))));
        // --8<-- [end:arrest]

        // --8<-- [start:prison]
        event.enqueueWork(() -> Prisons.register(new MyPrison()));
        // --8<-- [end:prison]

        // --8<-- [start:desk]
        // one more button for a pirate at the recruiter's desk
        MarineRecruiter.addPirateOptions(
                pirate -> List.of(new MarineRecruiter.Option("mymod:pardon",
                Component.literal("Show the letter"),
                Component.literal("A letter of pardon in your hand"),
                pirate.getMainHandItem().is(Items.PAPER),    // greyed without it
                asked -> {
                    CivilianReturn.free(asked);
                    return Component.literal("You are free to go.");
                })));
        // --8<-- [end:desk]
    }

    private static net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent event;
}
