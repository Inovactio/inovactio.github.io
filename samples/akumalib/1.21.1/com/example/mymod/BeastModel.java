package com.example.mymod;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;

// --8<-- [start:main]
public class BeastModel<T extends LivingEntity> extends HumanoidModel<T> {

    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(
                    ResourceLocation.fromNamespaceAndPath("mymod", "beast"), "main");

    public BeastModel(ModelPart root) {
        super(root);
    }
}
// --8<-- [end:main]
