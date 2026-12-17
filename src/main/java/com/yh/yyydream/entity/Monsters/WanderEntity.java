package com.yh.yyydream.entity.Monsters;

import com.yh.yyydream.entity.AI.CustomAttackGoal;
import com.yh.yyydream.entity.AI.CustomMoveGoal;
import com.yh.yyydream.entity.projectile.DreadstarBulletEntity;
import com.yh.yyydream.init.ModEntities;
import com.yh.yyydream.util.PathGround;
import com.yh.yyydream.util.YDBodyRotationControl;
import com.yh.yyydream.util.YyyAnimationController;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.BodyRotationControl;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.object.PlayState;

public class WanderEntity extends CustomMonster {
    public WanderEntity(EntityType entity, Level level) {
        super(entity, level);
        this.xpReward = 2;
        this.setMaxUpStep(1.0F);
    }
    //常量
    private int beam_cooldown = 0;
    private int shoot_cooldown = 0;
    public static final int BEAM_COOLDOWN = 200;
    public static final int SHOOT_COOLDOWN = 100;
    //动作
    public static final RawAnimation IDLE= RawAnimation.begin().thenLoop("idle");
    public static final RawAnimation MOVE= RawAnimation.begin().thenLoop("move");
    public static final RawAnimation BEAM= RawAnimation.begin().thenPlay("beam");
    public static final RawAnimation BULLET= RawAnimation.begin().thenPlay("bullet");
    //动作控制器
    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllerRegistrar) {
        controllerRegistrar.add(new AnimationController<>(this, "movement_c", 2, state -> {
            if (getAttackState() != 0) {
                return PlayState.STOP;
            }
            if (state.isMoving()) {
                state.setAnimation(MOVE);
            } else {
                state.setAnimation(IDLE);
            }
            return PlayState.CONTINUE;
        }));
        AnimationController<WanderEntity> attackController = new YyyAnimationController<>(this, "attack_c", 2, state -> {
            return PlayState.CONTINUE;
        });
        attackController.triggerableAnim("beam", BEAM);
        attackController.triggerableAnim("bullet", BULLET);
        controllerRegistrar.add(attackController);
    }
    //
    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 20)
                .add(Attributes.FOLLOW_RANGE, 16.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.2F)
                .add(Attributes.ATTACK_DAMAGE, 8)
                .add(Attributes.ARMOR, 5)
                .add(Attributes.ARMOR_TOUGHNESS, 1)
                .add(Attributes.ATTACK_KNOCKBACK, 0.5D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.34754F);
    }
    @Override
    public boolean canBeAffected(MobEffectInstance p_31495_) {
        return super.canBeAffected(p_31495_);
    }
    @Override
    public void die(DamageSource damageSource) {
        super.die(damageSource);
    }
    @Override
    protected BodyRotationControl createBodyControl() {
        return new YDBodyRotationControl(this);
    }
    protected PathNavigation createNavigation(Level worldIn) {
        return new PathGround(this, worldIn);
    }
    @Override
    public void tick() {
        super.tick();
        if (beam_cooldown > 0) beam_cooldown--;
        if (shoot_cooldown > 0) shoot_cooldown--;
        if (this.getAttackState() == 2) {
            if (this.attackTicks == 14) {
                for (int i = 0; i < 2; i++) {
                    DreadstarBulletEntity projectile = new DreadstarBulletEntity(
                            ModEntities.DREADSTAR_BULLET.get(), level(), 8
                    );
                    projectile.setOwner(this);
                    Vec3 forward = this.getLookAngle();
                    Vec3 left = new Vec3(forward.z, 0, -forward.x); // 水平向左
                    float side = (i == 0) ? 1.0F : -1.0F;
                    double spawnX = this.getX() + forward.x * 1.1 + left.x * 1.2 * side;
                    double spawnY = this.getY() + 0.8;
                    double spawnZ = this.getZ() + forward.z * 1.1 + left.z * 1.2 * side;
                    projectile.setPos(spawnX, spawnY, spawnZ);
                    float pitchOffset = (float) (random.nextInt(5) - 2);
                    float yaw = this.getYRot();
                    float pitch = this.getXRot() + pitchOffset -5.0F;
                    float speed = 1.4F;
                    float inaccuracy = 0.05F;
                    projectile.shootFromRotation(this, pitch, yaw, 0.0F, speed, inaccuracy);
                    level().addFreshEntity(projectile);
                }
            }
        }
    }
    @Override
    protected void registerGoals() {
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
        this.goalSelector.addGoal(9, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(7, new RandomStrollGoal(this, 1.0D, 80));
        this.goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(6, new CustomMoveGoal(this, false, 1.0D) {
            @Override
            public boolean canUse() {
                return super.canUse();
            }
        });
        this.goalSelector.addGoal(5, new MeleeAttackGoal(this, 1.0, true));
        this.goalSelector.addGoal(4, new CustomAttackGoal(this, 0, 1, 0, 41, 14, 16.0F) {
            @Override
            public boolean canUse() {
                return super.canUse() && WanderEntity.this.getRandom().nextFloat() * 100.0F < 25f && WanderEntity.this.beam_cooldown <= 0 && entity.distanceTo(entity.getTarget()) >= 6F;
            }
            @Override
            public void start() {
                super.start();
            }
            @Override
            public void stop() {
                super.stop();
                WanderEntity.this.beam_cooldown = BEAM_COOLDOWN;
            }
        });
        this.goalSelector.addGoal(4, new CustomAttackGoal(this, 0, 2, 0, 32, 10, 12.0F) {
            @Override
            public boolean canUse() {
                return super.canUse() && WanderEntity.this.getRandom().nextFloat() * 100.0F < 45f && WanderEntity.this.shoot_cooldown <= 0 && entity.distanceTo(entity.getTarget()) >= 4F;
            }
            @Override
            public void start() {
                super.start();
            }
            @Override
            public void stop() {
                super.stop();
                WanderEntity.this.shoot_cooldown = SHOOT_COOLDOWN;
            }
        });
    }
    //数据储存
    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
    }
    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
    }
    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
    }
}
