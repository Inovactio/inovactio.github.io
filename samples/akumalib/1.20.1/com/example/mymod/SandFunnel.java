package com.example.mymod;

import com.inovactio.akumalib.api.entities.abilities.TornadoEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;

// --8<-- [start:main]
public class SandFunnel extends TornadoEntity {

    public SandFunnel(EntityType<?> type, Level level) {
        super(type, level);
    }

    public SandFunnel(Level level, LivingEntity owner) {
        super(level, owner, MyEntities.SAND_FUNNEL.get());
    }

    /** Every 2 seconds, on the server. */
    @Override
    public void spawnParticles() {
    }

    /** Sand: the rain puts it out. */
    @Override protected boolean isQuenchedByRain() { return true; }
    /** The ability does the damage. */
    @Override protected boolean hurtsOnContact() { return false; }
}
// --8<-- [end:main]
