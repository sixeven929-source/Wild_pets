package com.forestpets.entity;

import com.forestpets.registry.ModSounds;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import software.bernie.geckolib.animation.RawAnimation;

public class BeaverEntity extends PetAnimal {
    private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("animation.beaver.idle");
    private static final RawAnimation WALK = RawAnimation.begin().thenLoop("animation.beaver.walk");
    private static final RawAnimation SIT = RawAnimation.begin().thenLoop("animation.beaver.sit");

    public BeaverEntity(EntityType<? extends BeaverEntity> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return TamableAnimalAttributes.base()
                .add(Attributes.MOVEMENT_SPEED, 0.26)
                .add(Attributes.MAX_HEALTH, 20.0)
                .add(Attributes.ATTACK_DAMAGE, 2.0)
                .add(Attributes.FOLLOW_RANGE, 16.0)
                .add(Attributes.STEP_HEIGHT, 0.6);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(1, new FloatGoal(this));
        goalSelector.addGoal(2, new SitGoal(this));
        goalSelector.addGoal(3, new PanicGoal(this, 1.5) {
            @Override
            public boolean canUse() {
                return !isTame() && super.canUse();
            }
        });
        goalSelector.addGoal(4, new BreedGoal(this, 1.0));
        goalSelector.addGoal(5, new TemptGoal(this, 1.1,
                stack -> stack.is(Items.APPLE), false));
        goalSelector.addGoal(6, new net.minecraft.world.entity.ai.goal.FollowOwnerGoal(this, 1.2, 10.0F, 2.0F));
        goalSelector.addGoal(7, new FollowParentGoal(this, 1.1));
        goalSelector.addGoal(8, new WaterAvoidingRandomStrollGoal(this, 1.0));
        goalSelector.addGoal(9, new LookAtPlayerGoal(this, Player.class, 6.0F));
        goalSelector.addGoal(10, new RandomLookAroundGoal(this));
    }

    @Override
    protected boolean isTamingItem(ItemStack stack) {
        return stack.is(Items.APPLE);
    }

    @Override
    protected double wildMaxHealth() {
        return 20.0;
    }

    @Override
    protected double tamedMaxHealth() {
        return 30.0;
    }

    @Override
    protected RawAnimation idleAnim() {
        return IDLE;
    }

    @Override
    protected RawAnimation walkAnim() {
        return WALK;
    }

    @Override
    protected RawAnimation sitAnim() {
        return SIT;
    }

    @Override
    public SoundEvent getAmbientSound() {
        return ModSounds.BEAVER_IDLE.get();
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return ModSounds.BEAVER_HURT.get();
    }

    @Override
    protected SoundEvent getDeathSound() {
        return ModSounds.BEAVER_DEATH.get();
    }
}
