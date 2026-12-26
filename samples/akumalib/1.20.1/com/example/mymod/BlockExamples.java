package com.example.mymod;

import com.inovactio.akumalib.api.common.BlockHighlightManager;
import com.inovactio.akumalib.api.common.EntityHighlights;
import com.inovactio.akumalib.api.common.TemporaryBlocks;
import com.inovactio.akumalib.util.AkumaProtection;
import com.inovactio.akumalib.util.AkumaTickQueue;
import com.inovactio.akumalib.util.BlockScan;
import com.inovactio.akumalib.util.BlockWrites;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.protection.DefaultProtectionRules;

public class BlockExamples {

    static void groups(LivingEntity user, BlockPos pos, Iterable<BlockPos> hole) {
        // --8<-- [start:cut]
        TemporaryBlocks.Group group = TemporaryBlocks.open(user);
        for (BlockPos place : hole) {
            // the block goes, and comes back with the others
            group.cut(user, place, DefaultProtectionRules.CORE_FOLIAGE);
        }
        // or another block in its place
        group.swap(
                user, pos, Blocks.STONE.defaultBlockState(), DefaultProtectionRules.CORE_FOLIAGE);

        AkumaTickQueue.runIn(200, group::remove);
        // --8<-- [end:cut]
    }

    static void protection(LivingEntity user, LivingEntity target, BlockPos pos, AbilityCore<?> core) {
        // --8<-- [start:protection]
        // where a body lands, or where the one you pull stands
        if (!AkumaProtection.canUseAbilityAt(target, core)) {
            return;
        }
        // before you change a block without `TemporaryBlocks` nor `NuWorld`
        if (AkumaProtection.canBreakBlocksAt(user, pos)) {
            user.level().destroyBlock(pos, false);
        }
        // --8<-- [end:protection]
    }

    static void watch() {
        // --8<-- [start:watch]
        // once, in your mod's constructor. Note the place, and act on a later tick
        BlockWrites.watch(
                MyDungeon.LEVEL, (level, pos, before, now) -> CHANGED.add(pos.immutable()));
        // --8<-- [end:watch]
    }

    private static final Set<BlockPos> CHANGED = new HashSet<>();

    static void show(ServerPlayer player, List<BlockPos> ores, Entity target) {
        // --8<-- [start:show]
        // for this player only, for 8 seconds. The first two digits of the colour: its opacity
        UUID group = UUID.nameUUIDFromBytes(("ores" + player.getUUID()).getBytes());
        BlockHighlightManager.show(player, group, ores, 0xA0FFD700, 160);

        // a body, through walls, in pink
        EntityHighlights.mark(player, target, 600, 0xFFFF40BE);
        // --8<-- [end:show]
    }

    static void scan(LivingEntity user, Vec3 point) {
        // --8<-- [start:scan]
        // the logs up to 6 blocks to each side and below him; it stops counting at 20
        int logs = BlockScan.countAround(user, BlockTags.LOGS, 6, 20);
        // the middle of the nearest one, or null
        Vec3 nearest = BlockScan.nearest(user.level(), point, 6, BlockTags.LOGS);
        // --8<-- [end:scan]
    }
}
