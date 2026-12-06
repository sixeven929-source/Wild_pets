package com.forestpets.client;

import com.forestpets.ForestPetsMod;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import software.bernie.geckolib.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;

public class PetModel<T extends Entity & GeoAnimatable> extends GeoModel<T> {
    private final ResourceLocation model;
    private final ResourceLocation texture;
    private final ResourceLocation animation;

    public PetModel(String name) {
        this.model = ResourceLocation.fromNamespaceAndPath(ForestPetsMod.MODID, "geo/" + name + ".geo.json");
        this.texture = ResourceLocation.fromNamespaceAndPath(ForestPetsMod.MODID, "textures/entity/" + name + ".png");
        this.animation = ResourceLocation.fromNamespaceAndPath(ForestPetsMod.MODID, "animations/" + name + ".animation.json");
    }

    @Override
    public ResourceLocation getModelResource(T animatable) {
        return model;
    }

    @Override
    public ResourceLocation getTextureResource(T animatable) {
        return texture;
    }

    @Override
    public ResourceLocation getAnimationResource(T animatable) {
        return animation;
    }
}
