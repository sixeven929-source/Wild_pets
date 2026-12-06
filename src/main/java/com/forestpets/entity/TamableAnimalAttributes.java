package com.forestpets.entity;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;

final class TamableAnimalAttributes {
    private TamableAnimalAttributes() {
    }

    static AttributeSupplier.Builder base() {
        return Mob.createMobAttributes();
    }
}
