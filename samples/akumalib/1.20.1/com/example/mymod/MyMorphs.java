package com.example.mymod;

import com.inovactio.akumalib.api.morph.DataMorphInfo;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraftforge.registries.RegistryObject;
import xyz.pixelatedw.mineminenomi.api.morph.MorphInfo;

public class MyMorphs {

    // --8<-- [start:info]
    private static final EntityDimensions STANDING = EntityDimensions.scalable(1.2F, 2.6F);
    private static final EntityDimensions CROUCHING = EntityDimensions.scalable(1.2F, 2.2F);

    public static final RegistryObject<MorphInfo> BEAST =
            MyContent.REGISTRY.registerMorph("beast",
            () -> new DataMorphInfo(MyPoints.BEAST)
                    .texture(texture("beast"))
                    .box(STANDING, CROUCHING)
                    .eyes(2.3F, 1.9F)
                    .shadow(0.8F)
                    .zoom(2.0));

    /** A hybrid: claws over the player, whose arms are hidden. */
    public static final RegistryObject<MorphInfo> HYBRID =
            MyContent.REGISTRY.registerMorph("hybrid",
            () -> new DataMorphInfo(MyPoints.HYBRID)
                    .texture(texture("hybrid"))
                    .partial()
                    .hidesArms());

    private static ResourceLocation texture(String name) {
        return new ResourceLocation(
                "mymod", "textures/models/morphs/" + name + ".png");
    }
    // --8<-- [end:info]

    public static RegistryObject<MorphInfo> STONE_GIANT;
    public static RegistryObject<MorphInfo> STONE_COLOSSUS;
    public static RegistryObject<MorphInfo> MECH;
    public static RegistryObject<MorphInfo> MECH_COLOSSUS;
}
