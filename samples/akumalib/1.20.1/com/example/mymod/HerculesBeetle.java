package com.example.mymod;

import com.inovactio.akumalib.api.entities.creatures.CatchableFlyingCreature;
import com.inovactio.akumalib.api.entities.creatures.CreaturePerch;
import com.inovactio.akumalib.api.entities.creatures.CreatureReaction;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.level.Level;

// --8<-- [start:main]
public class HerculesBeetle extends CatchableFlyingCreature {

    public HerculesBeetle(EntityType<? extends HerculesBeetle> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return createCatchableFlyingAttributes();
    }

    @Override public CreatureReaction getReaction() { return CreatureReaction.TAKE_OFF; }
    /** One in twenty has the second texture. */
    @Override protected float getRareVariantChance() { return 0.05F; }
    /** It waits on the side of a trunk. */
    @Override
    public CreaturePerch getPerch() {
        return CreaturePerch.onSide(BlockTags.LOGS);
    }
}
// --8<-- [end:main]
