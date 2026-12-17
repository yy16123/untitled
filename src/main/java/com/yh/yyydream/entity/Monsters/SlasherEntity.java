package com.yh.yyydream.entity.Monsters;

import com.yh.yyydream.entity.AI.CustomAttackGoal;
import com.yh.yyydream.entity.AI.CustomMoveGoal;
import com.yh.yyydream.entity.Bosses.DreadStarEntity;
import com.yh.yyydream.util.PathGround;
import com.yh.yyydream.util.YDBodyRotationControl;
import com.yh.yyydream.util.YyyAnimationController;
import com.yh.yyydream.util.YyyUtil;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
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
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.object.PlayState;

import java.util.List;

public class SlasherEntity extends CustomMonster {
    public SlasherEntity(EntityType entity, Level level) {
        super(entity, level);
        this.xpReward = 10;
        this.setMaxUpStep(1.5F);
    }
    //variable
    private boolean lastAttackWasRight = false;
    public static final RawAnimation LA = RawAnimation.begin().thenPlay("attackleft");
    public static final RawAnimation RA = RawAnimation.begin().thenPlay("attackright");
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
    public static final RawAnimation IDLE= RawAnimation.begin().thenLoop("idle");
    public static final RawAnimation MOVE= RawAnimation.begin().thenLoop("move");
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
    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllerRegistrar) {
        controllerRegistrar.add(new AnimationController<>(this, "movement_c", 2, state -> {
            if (getAttackState() != 0) {
                return PlayState.STOP;
            }
            if (this.getDeltaMovement().horizontalDistance() > 0.01 && this.onGround()) {
                state.setAnimation(MOVE);
            } else {
                state.setAnimation(IDLE);
            }
            return PlayState.CONTINUE;
        }));
        AnimationController<SlasherEntity> attackController =
                new YyyAnimationController<>(this, "attack_c", 2, state -> PlayState.CONTINUE);
        attackController.triggerableAnim("attackleft", LA);
        attackController.triggerableAnim("attackright", RA);
        controllerRegistrar.add(attackController);
    }
    protected PathNavigation createNavigation(Level worldIn) {
        return new PathGround(this, worldIn);
    }
    @Override
    public void tick() {
        super.tick();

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
                return super.canUse() && SlasherEntity.this.getRandom().nextFloat() * 100.0F < 60f;
            }
            @Override
            public void start() {
                super.start();
                String animName = lastAttackWasRight ? "attackleft" : "attackright";
                lastAttackWasRight = !lastAttackWasRight;
                SlasherEntity.this.triggerAnim("attack_c", animName);
            }
        });
    }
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
