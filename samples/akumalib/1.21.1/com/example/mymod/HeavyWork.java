package com.example.mymod;

import com.inovactio.akumalib.util.FruitRegister;
import com.inovactio.akumalib.util.LoadedRay;
import com.inovactio.akumalib.util.SpreadWork;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import xyz.pixelatedw.mineminenomi.api.blockgen.SimpleBlockPlacer;

public class HeavyWork {

    static void ray(Level level, LivingEntity user, Vec3 from, Vec3 to) {
        // --8<-- [start:ray]
        BlockHitResult hit = LoadedRay.clip(level, new ClipContext(from, to,
                ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, user), user);
        // 0 to 1: how much of the way is in the loaded world
        double loaded = LoadedRay.loadedShare(level, from, to);
        // --8<-- [end:ray]
    }

    static void spread(ServerLevel level, BlockPos centre, List<Entity> volley) {
        // --8<-- [start:spread]
        // a ball of a hundred thousand blocks, over a few ticks
        SimpleBlockPlacer placer = new SimpleBlockPlacer()
                .setSize(40)
                .setBlock(Blocks.AIR.defaultBlockState());
        SpreadWork.carve(level, placer, centre);
        // hundreds of entities, 64 at each tick
        volley.forEach(shot -> SpreadWork.add(level, shot));
        // --8<-- [end:spread]
    }

    static void fruits(MinecraftServer server) {
        // --8<-- [start:fruits]
        // empty unless Mine Mine no Mi keeps one fruit of each kind per world
        if (FruitRegister.ruleOn()) {
            for (FruitRegister.Entry entry : FruitRegister.taken(server, false)) {
                System.out.println(entry.fruit() + ": " + entry.state());
            }
        }
        // --8<-- [end:fruits]
    }
}
