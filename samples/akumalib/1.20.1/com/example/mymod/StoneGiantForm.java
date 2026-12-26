package com.example.mymod;

import com.inovactio.akumalib.api.morph.MatterBodyMorphInfo;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.registries.RegistryObject;
import xyz.pixelatedw.mineminenomi.api.morph.MorphInfo;

public class StoneGiantForm {

    static ResourceLocation stoneSkin(LivingEntity entity) { return null; }

    // --8<-- [start:matter]
    public static final RegistryObject<MorphInfo> STONE_GIANT =
            MyContent.REGISTRY.registerMorph("stone_giant",
            () -> new MatterBodyMorphInfo(2.5F, entity -> stoneSkin(entity), MyPoints.BEAST));
    // --8<-- [end:matter]
}
