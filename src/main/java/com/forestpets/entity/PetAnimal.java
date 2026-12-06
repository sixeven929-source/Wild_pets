package com.forestpets.entity;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.event.EventHooks;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.AnimationState;
import software.bernie.geckolib.animation.PlayState;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;

/**
 * Base de las mascotas (castor y lobo): domesticables con comida, se sientan con clic derecho,
 * siguen al dueño y usan animaciones GeckoLib (walk / idle / sit).
 */
public abstract class PetAnimal extends TamableAnimal implements GeoEntity {
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    protected PetAnimal(EntityType<? extends PetAnimal> type, Level level) {
        super(type, level);
    }

    /** Item con el que se doma (1/3 de probabilidad por item). */
    protected abstract boolean isTamingItem(ItemStack stack);

    protected abstract double wildMaxHealth();

    protected abstract double tamedMaxHealth();

    protected abstract RawAnimation idleAnim();

    protected abstract RawAnimation walkAnim();

    protected abstract RawAnimation sitAnim();

    /** Animación al correr/perseguir; por defecto igual que caminar. */
    protected RawAnimation runAnim() {
        return walkAnim();
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return isTamingItem(stack);
    }

    @Override
    public void setTame(boolean tame, boolean applyTamingSideEffects) {
        super.setTame(tame, applyTamingSideEffects);
        double max = tame ? tamedMaxHealth() : wildMaxHealth();
        getAttribute(Attributes.MAX_HEALTH).setBaseValue(max);
        if (tame && applyTamingSideEffects) {
            setHealth((float) max);
        }
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (isTame()) {
            // Curar con comida
            if (isFood(stack) && getHealth() < getMaxHealth()) {
                if (!level().isClientSide) {
                    FoodProperties food = stack.get(DataComponents.FOOD);
                    heal(food != null ? Math.max(2.0F, food.nutrition()) : 2.0F);
                    stack.consume(1, player);
                }
                return InteractionResult.sidedSuccess(level().isClientSide);
            }
            // Reproducción u otras interacciones de Animal
            InteractionResult result = super.mobInteract(player, hand);
            if (result.consumesAction()) {
                return result;
            }
            // Sentar / levantar (solo el dueño)
            if (isOwnedBy(player)) {
                if (!level().isClientSide) {
                    setOrderedToSit(!isOrderedToSit());
                    jumping = false;
                    navigation.stop();
                    setTarget(null);
                }
                return InteractionResult.sidedSuccess(level().isClientSide);
            }
            return result;
        }

        // Domesticar
        if (isTamingItem(stack)) {
            if (!level().isClientSide) {
                stack.consume(1, player);
                if (random.nextInt(3) == 0 && !EventHooks.onAnimalTame(this, player)) {
                    tame(player);
                    navigation.stop();
                    setTarget(null);
                    setOrderedToSit(true);
                    level().broadcastEntityEvent(this, (byte) 7);
                } else {
                    level().broadcastEntityEvent(this, (byte) 6);
                }
            }
            return InteractionResult.sidedSuccess(level().isClientSide);
        }
        return super.mobInteract(player, hand);
    }

    @Override
    public AgeableMob getBreedOffspring(net.minecraft.server.level.ServerLevel level, AgeableMob partner) {
        AgeableMob baby = (AgeableMob) getType().create(level);
        if (baby instanceof TamableAnimal tamable && getOwnerUUID() != null) {
            tamable.setOwnerUUID(getOwnerUUID());
            tamable.setTame(true, true);
        }
        return baby;
    }

    // ------------------------------------------------------------------ GeckoLib

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "main", 4, this::mainPredicate));
        registerExtraControllers(controllers);
    }

    protected void registerExtraControllers(AnimatableManager.ControllerRegistrar controllers) {
    }

    private PlayState mainPredicate(AnimationState<PetAnimal> state) {
        if (isInSittingPose()) {
            return state.setAndContinue(sitAnim());
        }
        if (state.isMoving()) {
            return state.setAndContinue(isAggressive() ? runAnim() : walkAnim());
        }
        return state.setAndContinue(idleAnim());
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }
}
