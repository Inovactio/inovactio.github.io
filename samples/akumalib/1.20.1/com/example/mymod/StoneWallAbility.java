package com.example.mymod;

import com.inovactio.akumalib.api.abilities.WallAbility;
import com.inovactio.akumalib.util.PanelWalls;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.phys.Vec3;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;

// --8<-- [start:main]
public class StoneWallAbility extends WallAbility {

    public StoneWallAbility(AbilityCore<StoneWallAbility> core) {
        super(core, 200, 160.0F);    // stands 200 ticks at most, then its cooldown
    }

    /** Five panels side by side, 2 blocks ahead, 3 blocks high. */
    @Override
    protected boolean raise(ServerLevel level, LivingEntity user) {
        return PanelWalls.raise(level, user, 5, 2, 4, 3,
                (foot, facing) -> this.panel(this.newPanel(level, foot, facing))) != null;
    }

    private Entity newPanel(ServerLevel level, BlockPos foot, Direction facing) {
        Vec3 at = Vec3.atBottomCenterOf(foot);
        ArmorStand panel = new ArmorStand(level, at.x, at.y, at.z);
        panel.setYRot(facing.toYRot());
        return panel;    // your own entity here
    }
}
// --8<-- [end:main]
