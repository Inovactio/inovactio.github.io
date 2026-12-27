package com.example.mymod;

import com.inovactio.akumalib.api.professions.talents.AkumaTalents;
import com.inovactio.akumalib.api.professions.talents.TalentEvent;
import java.util.function.Supplier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.helpers.AbilityHelper;
import xyz.pixelatedw.mineminenomi.init.ModNetwork;
import xyz.pixelatedw.mineminenomi.packets.server.SSyncAbilityDataPacket;

public class TalentExamples {

    static double size(Player player, double size) {
        // --8<-- [start:read]
        // 0.06 with two nodes of 3 %
        double bigger = AkumaTalents.total(player, MyProfessions.FISHER.get(), "bigger_catch");
        // --8<-- [end:read]
        return size * (1.0D + bigger);
    }

    static AbilityCore.Builder<GroundSlamAbility> rule(AbilityCore.Builder<GroundSlamAbility> builder) {
        // --8<-- [start:rule]
        // where you build the ability: who may have it
        return builder.setUnlockCheck(user -> user instanceof Player player
                && AkumaTalents.has(player, MyProfessions.FISHER.get(), "hook_shot"));
        // --8<-- [end:rule]
    }

    // --8<-- [start:event]
    /** Your two listeners, on the game's bus. */
    static void taken(TalentEvent.Taken event) {
        refresh(event.getEntity());
    }

    static void givenBack(TalentEvent.Reset event) {
        refresh(event.getEntity());
    }

    /** Gives the ability, or takes it back: it asks the rule above. */
    private static void refresh(Player player) {
        AbilityHelper.checkAndUnlockAbility(player, HOOK_SHOT.get());
        ModNetwork.sendTo(new SSyncAbilityDataPacket(player), player);
    }
    // --8<-- [end:event]

    private static final Supplier<AbilityCore<GroundSlamAbility>> HOOK_SHOT = MyAbilities.CLAW_STRIKE;

    static void reset(ServerPlayer player) {
        // --8<-- [start:reset]
        AkumaTalents.reset(player, MyProfessions.FISHER.get());
        // --8<-- [end:reset]
    }
}
