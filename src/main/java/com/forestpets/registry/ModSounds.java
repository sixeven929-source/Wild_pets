package com.forestpets.registry;

import com.forestpets.ForestPetsMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS =
            DeferredRegister.create(Registries.SOUND_EVENT, ForestPetsMod.MODID);

    public static final DeferredHolder<SoundEvent, SoundEvent> BEAVER_IDLE = reg("entity.beaver.idle");
    public static final DeferredHolder<SoundEvent, SoundEvent> BEAVER_HURT = reg("entity.beaver.hurt");
    public static final DeferredHolder<SoundEvent, SoundEvent> BEAVER_DEATH = reg("entity.beaver.death");
    public static final DeferredHolder<SoundEvent, SoundEvent> WOLF_IDLE = reg("entity.timber_wolf.idle");
    public static final DeferredHolder<SoundEvent, SoundEvent> COUGAR_IDLE = reg("entity.cougar.idle");
    public static final DeferredHolder<SoundEvent, SoundEvent> COUGAR_HURT = reg("entity.cougar.hurt");
    public static final DeferredHolder<SoundEvent, SoundEvent> COUGAR_DEATH = reg("entity.cougar.death");
    public static final DeferredHolder<SoundEvent, SoundEvent> COUGAR_BITE = reg("entity.cougar.bite");

    private static DeferredHolder<SoundEvent, SoundEvent> reg(String name) {
        return SOUNDS.register(name, () -> SoundEvent.createVariableRangeEvent(
                ResourceLocation.fromNamespaceAndPath(ForestPetsMod.MODID, name)));
    }
}
