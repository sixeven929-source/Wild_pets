package com.forestpets.entity;

import com.forestpets.registry.ModSounds;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.*;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Chicken;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.entity.animal.Rabbit;
import net.minecraft.world.entity.animal.Sheep;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.animation.Animation;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.PlayState;
import software.bernie.geckolib.animation.RawAnimation;

/** Puma domesticable con carne (como en el mod original). Salvaje: caza presas. */
public class CougarEntity extends PetAnimal {
    private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("animation.cougar.idle");
    private static final RawAnimation WALK = RawAnimation.begin().thenLoop("animation.cougar.walk");
    private static final RawAnimation RUN = RawAnimation.begin().thenLoop("animation.cougar.run");
    private static final RawAnimation SIT = RawAnimation.begin().thenLoop("animation.cougar.sit");
    private static final RawAnimation ATTACK =
            RawAnimation.begin().then("animation.cougar.attack", Animation.LoopType.PLAY_ONCE);

    public CougarEntity(EntityType<? extends CougarEntity> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return TamableAnimalAttributes.base()
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.MAX_HEALTH, 30.0)
                .add(Attributes.ATTACK_DAMAGE, 5.0)
                .add(Attributes.FOLLOW_RANGE, 16.0)
                .add(Attributes.STEP_HEIGHT, 0.6);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(1, new FloatGoal(this));
        goalSelector.addGoal(2, new SitGoal(this));
        goalSelector.addGoal(3, new LeapAtTargetGoal(this, 0.4F));
        goalSelector.addGoal(4, new MeleeAttackGoal(this, 1.3, true));
        goalSelector.addGoal(5, new FollowOwnerGoal(this, 1.2, 10.0F, 2.0F));
        goalSelector.addGoal(6, new BreedGoal(this, 1.0));
        goalSelector.addGoal(7, new WaterAvoidingRandomStrollGoal(this, 1.0));
        goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 8.0F));
        goalSelector.addGoal(9, new RandomLookAroundGoal(this));

        targetSelector.addGoal(1, new OwnerHurtByTargetGoal(this));
        targetSelector.addGoal(2, new OwnerHurtTargetGoal(this));
        targetSelector.addGoal(3, new HurtByTargetGoal(this));
        // Solo caza si es salvaje
        targetSelector.addGoal(4, new NonTameRandomTargetGoal<>(this, Animal.class, false,
                e -> e instanceof Sheep || e instanceof Pig || e instanceof Rabbit || e instanceof Chicken));
    }

    @Override
    public boolean wantsToAttack(LivingEntity target, LivingEntity owner) {
        if (target instanceof Creeper) {
            return false;
        }
        if (target instanceof TamableAnimal tamable) {
            return !tamable.isTame() || tamable.getOwner() != owner;
        }
        if (target instanceof Player targetPlayer && owner instanceof Player ownerPlayer
                && !ownerPlayer.canHarmPlayer(targetPlayer)) {
            return false;
        }
        return true;
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        boolean hit = super.doHurtTarget(target);
        if (hit) {
            playSound(ModSounds.COUGAR_BITE.get(), 1.0F, 1.0F);
            triggerAnim("attack", "attack");
        }
        return hit;
    }

    @Override
    protected void registerExtraControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "attack", 2, state -> PlayState.STOP)
                .triggerableAnim("attack", ATTACK));
    }

    @Override
    protected boolean isTamingItem(ItemStack stack) {
        return stack.is(ItemTags.MEAT);
    }

    @Override
    protected double wildMaxHealth() {
        return 30.0;
    }

    @Override
    protected double tamedMaxHealth() {
        return 40.0;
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
    protected RawAnimation runAnim() {
        return RUN;
    }

    @Override
    protected RawAnimation sitAnim() {
        return SIT;
    }

    @Override
    public SoundEvent getAmbientSound() {
        return ModSounds.COUGAR_IDLE.get();
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return ModSounds.COUGAR_HURT.get();
    }

    @Override
    protected SoundEvent getDeathSound() {
        return ModSounds.COUGAR_DEATH.get();
    }
}
