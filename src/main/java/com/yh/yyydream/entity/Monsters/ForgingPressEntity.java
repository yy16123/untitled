package com.yh.yyydream.entity.Monsters;

import com.yh.yyydream.entity.AI.CustomAttackGoal;
import com.yh.yyydream.entity.AI.CustomMoveGoal;
import com.yh.yyydream.util.*;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.BodyRotationControl;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class ForgingPressEntity extends ModMonster {
    public ForgingPressEntity(EntityType entity, Level level) {
        super(entity, level);
        this.xpReward = 10;
        this.setMaxUpStep(1.5F);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 80)
                .add(Attributes.FOLLOW_RANGE, 16.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.15F)
                .add(Attributes.ATTACK_DAMAGE, 1)
                .add(Attributes.ARMOR, 6)
                .add(Attributes.ARMOR_TOUGHNESS, 1)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0);
    }
    //variable
    private boolean lastAttackWasRight = false;
    private int eq_cooldown = 0;
    private int drill_cooldown = 0;
    public static final int EQ_COOLDOWN = 160;
    public static final int DRILL_COOLDOWN = 240;
    private static final EntityDataAccessor<Integer> ATTACK_SIDE =
            SynchedEntityData.defineId(ForgingPressEntity.class, EntityDataSerializers.INT);
    public int getAttackSide() {
        return this.entityData.get(ATTACK_SIDE);
    }
    //动作
    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState moveAnimationState = new AnimationState();
    public final AnimationState attackLeftAnimationState = new AnimationState();
    public final AnimationState attackRightAnimationState = new AnimationState();
    public final AnimationState eqAnimationState = new AnimationState();
    public final AnimationState drillAnimationState = new AnimationState();
    public AnimationState getAnimationState(String input) {
        switch (input) {
            case "idle":            return this.idleAnimationState;
            case "move":            return this.moveAnimationState;
            case "attackleft":           return this.attackLeftAnimationState;
            case "attackright":     return this.attackRightAnimationState;
            case "eq":           return this.eqAnimationState;
            case "drill":     return this.drillAnimationState;

            default:                return new AnimationState();
        }
    }
    public void stopAllAnimationStates() {
        this.attackRightAnimationState.stop();
        this.attackLeftAnimationState.stop();
        this.eqAnimationState.stop();
        this.drillAnimationState.stop();
    }
    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> p_21104_) {
        if (ATTACK_STATE.equals(p_21104_)) {
            switch (this.getAttackState()) {
                case 0 -> this.stopAllAnimationStates();
                case 1 -> {
                    this.stopAllAnimationStates();
                    switch (this.getAttackSide()) {
                        case 1 -> this.attackRightAnimationState.startIfStopped(this.tickCount);
                        default -> this.attackLeftAnimationState.startIfStopped(this.tickCount);
                    }
                }
                case 2 -> {
                    this.stopAllAnimationStates();
                    this.eqAnimationState.startIfStopped(this.tickCount);
                }
                case 3 -> {
                    this.stopAllAnimationStates();
                    this.drillAnimationState.startIfStopped(this.tickCount);
                }
            }
        }
        super.onSyncedDataUpdated(p_21104_);
    }

    //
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
        this.idleAnimationState.animateWhen(
                this.getAttackState() == 0, this.tickCount);
        if (eq_cooldown > 0) eq_cooldown--;
        if (drill_cooldown > 0) drill_cooldown--;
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
        this.goalSelector.addGoal(4, new CustomAttackGoal(this, 0, 3, 0, 39, 8, 5.5F) {
            @Override
            public boolean canUse() {
                return super.canUse() && ForgingPressEntity.this.getRandom().nextFloat() * 100.0F < 35f && ForgingPressEntity.this.drill_cooldown <= 0;
            }
            @Override
            public void stop() {
                super.stop();
                ForgingPressEntity.this.drill_cooldown = DRILL_COOLDOWN;
            }
        });
        this.goalSelector.addGoal(4, new CustomAttackGoal(this, 0, 2, 0, 35, 5, 5.5F) {
            @Override
            public boolean canUse() {
                return super.canUse() && ForgingPressEntity.this.getRandom().nextFloat() * 100.0F < 45f && ForgingPressEntity.this.eq_cooldown <= 0;
            }
            @Override
            public void stop() {
                super.stop();
                ForgingPressEntity.this.eq_cooldown = EQ_COOLDOWN;
            }
        });
        this.goalSelector.addGoal(5, new CustomAttackGoal(this, 0, 1, 0, 30, 5, 4.5F) {
            @Override
            public boolean canUse() {
                return super.canUse() && ForgingPressEntity.this.getRandom().nextFloat() * 100.0F < 60f;
            }
            @Override
            public void start() {
                boolean goRight = !lastAttackWasRight;
                lastAttackWasRight = goRight;
                ForgingPressEntity.this.entityData.set(ATTACK_SIDE, goRight ? 1 : 0);
                super.start();
            }
        });
    }
    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(ATTACK_SIDE, 0);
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
