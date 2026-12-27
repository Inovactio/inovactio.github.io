package com.example.mymod;

import com.inovactio.akumalib.api.entities.DecoyEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.level.Level;

// --8<-- [start:main]
public class SporeCopy extends DecoyEntity {

    public SporeCopy(EntityType<? extends SporeCopy> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return createDecoyAttributes(8.0D);    // its health
    }

    /** Its time is over, or its maker is gone. */
    @Override
    protected void fade(ServerLevel level) {
        this.discard();
    }

    /** Somebody destroyed it. */
    @Override
    protected void struckDown(ServerLevel level) {
        level.levelEvent(2009, this.blockPosition(), 0);    // a puff
        this.discard();
    }
}
// --8<-- [end:main]
