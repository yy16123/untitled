package com.yh.yyydream.entity.Monsters;

import com.yh.yyydream.entity.AI.CustomAttackGoal;
import com.yh.yyydream.entity.AI.CustomMoveGoal;
import com.yh.yyydream.entity.Bosses.DreadStarEntity;
import com.yh.yyydream.util.PathGround;
import com.yh.yyydream.util.YDBodyRotationControl;
import com.yh.yyydream.util.YyyUtil;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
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

import java.util.List;

public class SlasherEntity extends ModMonster {
    public SlasherEntity(EntityType entity, Level level) {
        super(entity, level);
        this.xpReward = 10;
        this.setMaxUpStep(1.5F);
    }
    //variable
    private boolean lastAttackWasRight = false;
    private int jump_cooldown = 0;
    private int spin_cooldown = 0;
    public static final int JUMP_COOLDOWN = 300;
    public static final int SPIN_COOLDOWN = 200;
    private static final EntityDataAccessor<Integer> ATTACK_SIDE =
            SynchedEntityData.defineId(SlasherEntity.class, EntityDataSerializers.INT);
    public int getAttackSide() {
        return this.entityData.get(ATTACK_SIDE);
    }

    //
    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 60)
                .add(Attributes.FOLLOW_RANGE, 20.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.35F)
                .add(Attributes.ATTACK_DAMAGE, 1)
                .add(Attributes.ARMOR, 5)
                .add(Attributes.ARMOR_TOUGHNESS, 0)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.3);
    }
    //动作
    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState moveAnimationState = new AnimationState();
    public final AnimationState attackLeftAnimationState = new AnimationState();
    public final AnimationState attackRightAnimationState = new AnimationState();
    public final AnimationState spinAnimationState = new AnimationState();
    public final AnimationState jumpAnimationState = new AnimationState();
    public AnimationState getAnimationState(String input) {
        switch (input) {
            case "idle":            return this.idleAnimationState;
            case "move":            return this.moveAnimationState;
            case "attackleft":           return this.attackLeftAnimationState;
            case "attackright":     return this.attackRightAnimationState;
            case "jump":           return this.jumpAnimationState;
            case "spin":     return this.spinAnimationState;

            default:                return new AnimationState();
        }
    }
    public void stopAllAnimationStates() {
        this.attackRightAnimationState.stop();
        this.attackLeftAnimationState.stop();
        this.spinAnimationState.stop();
        this.jumpAnimationState.stop();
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
                    this.jumpAnimationState.startIfStopped(this.tickCount);
                }
                case 3 -> {
                    this.stopAllAnimationStates();
                    this.spinAnimationState.startIfStopped(this.tickCount);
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
        if (spin_cooldown > 0) spin_cooldown--;
        if (jump_cooldown > 0) jump_cooldown--;
    }
    @Override
    public void aiStep() {
        super.aiStep();
        if (this.getAttackState() == 1) {
            if (this.attackTicks >= 5 && this.attackTicks <= 9) {
                LivingEntity target = this.getTarget();
                float dist = target != null ? (float) this.distanceTo(target) : 0;
                YyyUtil.pounce(this, this.attackTicks, 5, 3, true, 1.0F, dist);
                if (this.attackTicks == 9) {
                    AreaAttack(3.5F, 3, 180, 10F, 0, 0, 0.1f, false);
                }
            }
        }
    }
    //method
    private void AreaAttack(float range, float height, float arc, float damage, float hpdamage, int shieldbreakticks, float airborne, boolean knockback) {
        List<LivingEntity> entitiesHit = this.getEntityLivingBaseNearby(range, height, range, range);
        if (!this.level().isClientSide) {
            DamageSource damagesource = this.damageSources().mobAttack(this);
            for (LivingEntity entityHit : entitiesHit) {
                float entityHitAngle = (float) ((Math.atan2(entityHit.getZ() - this.getZ(), entityHit.getX() - this.getX()) * (180 / Math.PI) - 90) % 360);
                float entityAttackingAngle = this.yBodyRot % 360;
                if (entityHitAngle < 0) {
                    entityHitAngle += 360;
                }
                if (entityAttackingAngle < 0) {
                    entityAttackingAngle += 360;
                }
                float entityRelativeAngle = entityHitAngle - entityAttackingAngle;
                float entityHitDistance = (float) Math.sqrt((entityHit.getZ() - this.getZ()) * (entityHit.getZ() - this.getZ()) + (entityHit.getX() - this.getX()) * (entityHit.getX() - this.getX()));
                if (entityHitDistance <= range && (entityRelativeAngle <= arc / 2 && entityRelativeAngle >= -arc / 2) || (entityRelativeAngle >= 360 - arc / 2 || entityRelativeAngle <= -360 + arc / 2)) {
                    if (!(entityHit instanceof DreadStarEntity)) {
                        boolean flag = entityHit.hurt(damagesource, (float) (this.getAttributeValue(Attributes.ATTACK_DAMAGE) * damage + Math.min(this.getAttributeValue(Attributes.ATTACK_DAMAGE) * damage, entityHit.getMaxHealth() * hpdamage)));
                        if (entityHit.isDamageSourceBlocked(damagesource) && entityHit instanceof Player player && shieldbreakticks > 0) {
                            YyyUtil.disableShield(player, shieldbreakticks);
                        }

                        if (airborne > 0) {
                            entityHit.setDeltaMovement(entityHit.getDeltaMovement().add(0.0D, airborne, 0.0D));

                        }

//                        if (knockback) {
//                            launch(entityHit);
//                        }dont need launch now
                    }
                }
            }
        }
    }
    //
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
        this.goalSelector.addGoal(5, new CustomAttackGoal(this, 0, 1, 0, 15, 3, 3.5F) {
            @Override
            public boolean canUse() {
                return super.canUse() && SlasherEntity.this.getRandom().nextFloat() * 100.0F < 65f;
            }
            @Override
            public void start() {
                boolean goRight = !lastAttackWasRight;
                lastAttackWasRight = goRight;
                SlasherEntity.this.entityData.set(ATTACK_SIDE, goRight ? 1 : 0);
                super.start();
            }
        });
        this.goalSelector.addGoal(4, new CustomAttackGoal(this, 0, 2, 0, 30, 6, 8F) {
            @Override
            public boolean canUse() {
                return super.canUse() && SlasherEntity.this.getRandom().nextFloat() * 100.0F < 30f && SlasherEntity.this.jump_cooldown <= 0;
            }
            @Override
            public void stop() {
                super.stop();
                SlasherEntity.this.jump_cooldown = JUMP_COOLDOWN;
            }
        });
        this.goalSelector.addGoal(4, new CustomAttackGoal(this, 0, 3, 0, 40, 5, 5F) {
            @Override
            public boolean canUse() {
                return super.canUse() && SlasherEntity.this.getRandom().nextFloat() * 100.0F < 40f && SlasherEntity.this.spin_cooldown <= 0;
            }
            @Override
            public void stop() {
                super.stop();
                SlasherEntity.this.spin_cooldown = SPIN_COOLDOWN;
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
