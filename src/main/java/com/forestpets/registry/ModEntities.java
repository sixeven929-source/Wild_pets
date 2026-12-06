package com.forestpets.registry;

import com.forestpets.ForestPetsMod;
import com.forestpets.entity.BeaverEntity;
import com.forestpets.entity.CougarEntity;
import com.forestpets.entity.TimberWolfEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(Registries.ENTITY_TYPE, ForestPetsMod.MODID);

    public static final DeferredHolder<EntityType<?>, EntityType<BeaverEntity>> BEAVER =
            ENTITIES.register("beaver", () -> EntityType.Builder.of(BeaverEntity::new, MobCategory.CREATURE)
                    .sized(0.8f, 0.7f).clientTrackingRange(10).build("beaver"));

    public static final DeferredHolder<EntityType<?>, EntityType<TimberWolfEntity>> TIMBER_WOLF =
            ENTITIES.register("timber_wolf", () -> EntityType.Builder.of(TimberWolfEntity::new, MobCategory.CREATURE)
                    .sized(0.7f, 0.9f).clientTrackingRange(10).build("timber_wolf"));

    public static final DeferredHolder<EntityType<?>, EntityType<CougarEntity>> COUGAR =
            ENTITIES.register("cougar", () -> EntityType.Builder.of(CougarEntity::new, MobCategory.CREATURE)
                    .sized(0.9f, 1.0f).clientTrackingRange(10).build("cougar"));
}
