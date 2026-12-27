package com.example.mymod;

import com.inovactio.akumalib.api.common.AkumaShapes;
import com.inovactio.akumalib.api.common.TemporaryBlocks;
import com.inovactio.akumalib.util.AbilityContext;
import com.inovactio.akumalib.util.AkumaAim;
import com.inovactio.akumalib.util.AkumaSize;
import com.inovactio.akumalib.util.AkumaSpawnSize;
import com.inovactio.akumalib.util.AkumaTargeting;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import xyz.pixelatedw.mineminenomi.api.abilities.Ability;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;

public class WrittenSizes extends Ability {

    private static final double RADIUS = 8.0;

    public WrittenSizes(AbilityCore<WrittenSizes> core) {
        super(core);
    }

    static void hits(LivingEntity user, LivingEntity target, DamageSource source, float damage) {
        AbilityCore<?> core = ChargedBlowAbility.INSTANCE.get();
        // --8<-- [start:core]
        // no ability at hand, a projectile for example: its core is enough
        AkumaSize.hurtOf(user, core, target, source, damage);
        double reach = AkumaSize.reachOf(user, core, 5.0);
        // --8<-- [end:core]
    }

    private void blocks(LivingEntity user, ServerLevel level, BlockPos centre, TemporaryBlocks.Group group) {
        BlockState cream = Blocks.SNOW.defaultBlockState();
        // --8<-- [start:blocks]
        // 8 blocks around for a man, 16 for a body x4
        for (BlockPos pos : AkumaShapes.disc(user, this, centre, RADIUS)) {
            // ...
        }
        // the same round, laid as a thin layer on the ground, up to 2 blocks higher or lower
        AkumaShapes.layDisc(group, user, this, level, centre, RADIUS, cream, 2, 2);
        // --8<-- [end:blocks]
    }

    private void around(LivingEntity user, Vec3 spot) {
        // --8<-- [start:around]
        for (LivingEntity body : AkumaTargeting.around(user, this, spot, 4.0,
                other -> AkumaAim.mayFight(user, other, this.getCore()))) {
            // ...
        }
        // --8<-- [end:around]
    }

    private void spawn(LivingEntity user, ServerLevel level) {
        // --8<-- [start:spawn]
        SandFunnel funnel = new SandFunnel(MyEntities.SAND_FUNNEL.get(), level);
        level.addFreshEntity(AkumaSpawnSize.sized(funnel, user, this));
        // --8<-- [end:spawn]
    }

    static List<LivingEntity> fixed(LivingEntity user, AABB box) {
        // --8<-- [start:fixed]
        // exactly this box, whatever the size of the user
        return AbilityContext.fixed(() ->
                user.level().getEntitiesOfClass(LivingEntity.class, box));
        // --8<-- [end:fixed]
    }
}
