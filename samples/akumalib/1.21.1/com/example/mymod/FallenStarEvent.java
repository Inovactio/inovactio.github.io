package com.example.mymod;

import com.inovactio.akumalib.api.events.world.EventClock;
import com.inovactio.akumalib.api.events.world.WorldEvent;
import com.inovactio.akumalib.api.events.world.WorldEventType;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;

// --8<-- [start:main]
public class FallenStarEvent extends WorldEventType {

    public static final FallenStarEvent INSTANCE = new FallenStarEvent();

    private FallenStarEvent() {
        super(ResourceLocation.fromNamespaceAndPath("mymod", "fallen_star"));
    }

    /** From one to the next: 3 to 6 days. */
    @Override
    public long nextStartDelay(RandomSource random) {
        return EventClock.days(random, 3, 6);
    }

    /** It stays 12 hours of the game. */
    @Override
    public long duration(RandomSource random) {
        return EventClock.hours(12);
    }

    /** Empty: not this time, it tries again a minute later. */
    @Override
    public Optional<BlockPos> findPlace(
            ServerLevel level, ServerPlayer player, RandomSource random,
            CompoundTag data) {
        BlockPos near = player.blockPosition().offset(random.nextInt(200) - 100, 0, 100);
        return level.hasChunkAt(near)
                ? Optional.of(level.getHeightmapPos(Heightmap.Types.WORLD_SURFACE, near))
                : Optional.empty();
    }

    @Override
    public boolean start(ServerLevel level, WorldEvent event) {
        return level.setBlockAndUpdate(
                event.pos(), Blocks.GOLD_BLOCK.defaultBlockState());
    }

    /** Undo what `start` did. */
    @Override
    public void end(ServerLevel level, WorldEvent event) {
        if (level.getBlockState(event.pos()).is(Blocks.GOLD_BLOCK)) {
            level.removeBlock(event.pos(), false);
        }
    }

    /** Told to everybody. */
    @Override
    public Component startMessage(WorldEvent event) {
        return Component.literal("A star has fallen!");
    }

    /** What a barkeeper says of it, for its price. */
    @Override
    public Component rumour(WorldEvent event) {
        return Component.literal(
                "They say a star fell near " + event.pos().toShortString());
    }
}
// --8<-- [end:main]
