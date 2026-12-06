package com.forestpets.client;

import com.forestpets.ForestPetsMod;
import com.forestpets.registry.ModEntities;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

@EventBusSubscriber(modid = ForestPetsMod.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ForestPetsClient {
    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.BEAVER.get(),
                ctx -> new GeoEntityRenderer<>(ctx, new PetModel<>("beaver")));
        event.registerEntityRenderer(ModEntities.TIMBER_WOLF.get(),
                ctx -> new GeoEntityRenderer<>(ctx, new PetModel<>("timber_wolf")));
        event.registerEntityRenderer(ModEntities.COUGAR.get(),
                ctx -> new GeoEntityRenderer<>(ctx, new PetModel<>("cougar")));
    }
}
