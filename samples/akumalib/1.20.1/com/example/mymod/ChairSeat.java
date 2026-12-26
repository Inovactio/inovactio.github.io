package com.example.mymod;

import com.inovactio.akumalib.api.entities.UnseenSeat;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

// --8<-- [start:main]
public class ChairSeat extends UnseenSeat {

    public ChairSeat(EntityType<? extends ChairSeat> type, Level level) {
        super(type, level);
    }

    /** It goes when nobody sits on it, or when the chair is gone. */
    @Override
    protected boolean stays() {
        return super.stays() && !this.level().getBlockState(this.blockPosition()).isAir();
    }
}
// --8<-- [end:main]
