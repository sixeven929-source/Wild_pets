package com.forestpets.registry;

import com.forestpets.ForestPetsMod;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ForestPetsMod.MODID);

    public static final DeferredItem<DeferredSpawnEggItem> BEAVER_SPAWN_EGG = ITEMS.register("beaver_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntities.BEAVER, 0x6B4423, 0x3A2412, new Item.Properties()));
    public static final DeferredItem<DeferredSpawnEggItem> TIMBER_WOLF_SPAWN_EGG = ITEMS.register("timber_wolf_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntities.TIMBER_WOLF, 0x808080, 0x4D4D4D, new Item.Properties()));
    public static final DeferredItem<DeferredSpawnEggItem> COUGAR_SPAWN_EGG = ITEMS.register("cougar_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntities.COUGAR, 0xC9A066, 0x8A6A3A, new Item.Properties()));
}
