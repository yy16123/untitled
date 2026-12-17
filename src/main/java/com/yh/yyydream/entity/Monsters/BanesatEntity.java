package com.yh.yyydream.entity.Monsters;

import com.yh.yyydream.entity.AI.CustomAttackGoal;
import com.yh.yyydream.entity.AI.CustomMoveGoal;
import com.yh.yyydream.entity.AI.CustomStateGoal;
import com.yh.yyydream.entity.Bosses.DreadStarEntity;
import com.yh.yyydream.entity.projectile.BanesatBeamEntity;
import com.yh.yyydream.init.ModEntities;
import com.yh.yyydream.util.*;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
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

public class BanesatEntity extends CustomMonster {
    public BanesatEntity(EntityType entity, Level level) {
        super(entity, level);
        this.xpReward = 15;
        this.setMaxUpStep(1.3F);
    }
    //variable
    private int beam_cooldown = 0;
    public static final int BEAM_COOLDOWN = 200;
    private int smash_cooldown = 0;
    public static final int SMASH_COOLDOWN = 100;
    private int punch_cooldown = 0;
    public static final int PUNCH_COOLDOWN = 100;
    private int gun_cooldown = 0;
    public static final int GUN_COOLDOWN = 200;
    private int parry_cooldown = 0;
    public static final int PARRY_COOLDOWN = 200;
    private boolean hasParried = false;
    public boolean canParry() {
        return !hasParried
                && parry_cooldown <= 0
                && getRandom().nextFloat() * 100.0F < 50f
                && (getAttackState() == 0);
    }
    public boolean isBlocking() {
        return getAttackState() == 6 && attackTicks <= 15;
    }
    //动作
    public static final RawAnimation IDLE= RawAnimation.begin().thenLoop("idle");
    public static final RawAnimation MOVE= RawAnimation.begin().thenPlay("move");
    public static final RawAnimation LA= RawAnimation.begin().thenPlay("leftattack");
    public static final RawAnimation RA= RawAnimation.begin().thenPlay("rightattack");
    public static final RawAnimation BEAM= RawAnimation.begin().thenPlay("beam");
    public static final RawAnimation SMASH= RawAnimation.begin().thenPlay("smash");
    public static final RawAnimation PUNCH= RawAnimation.begin().thenPlay("punch");
    public static final RawAnimation GUN= RawAnimation.begin().thenPlay("gun");
    public static final RawAnimation PARRY= RawAnimation.begin().thenPlay("parry");
    //动作控制器
    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllerRegistrar) {
        controllerRegistrar.add(new AnimationController<>(this, "movement_c", 3, state -> {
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
        AnimationController<BanesatEntity> attackController = new YyyAnimationController<>(this, "attack_c", 2, state -> {
            return PlayState.CONTINUE;
        });
        attackController.triggerableAnim("leftattack", LA);
        attackController.triggerableAnim("rightattack", RA);
        attackController.triggerableAnim("beam", BEAM);
        attackController.triggerableAnim("smash", SMASH);
        attackController.triggerableAnim("punch", PUNCH);
        attackController.triggerableAnim("gun", GUN);
        attackController.triggerableAnim("parry", PARRY);
        controllerRegistrar.add(attackController);
    }
    //
    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 180)
                .add(Attributes.FOLLOW_RANGE, 20.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.3F)
                .add(Attributes.ATTACK_DAMAGE, 1)
                .add(Attributes.ARMOR, 10)
                .add(Attributes.ARMOR_TOUGHNESS, 5)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0);
    }
    @Override
    public boolean hurt(DamageSource source, float amount) {
        // 穿透无敌的伤害不格挡
        if (!source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            // 已经在格挡帧内完全免疫
            if (isBlocking()) {
                playSound(SoundEvents.ANVIL_LAND, 1.0F, 1.0F);
                return false;
            }
            // 触发招架
            if (!level().isClientSide && canParry() && amount > 2) {
                hasParried = true;
                setAttackState(6);
                playSound(SoundEvents.ANVIL_LAND, 1.0F, 1.0F);
                CameraShake.cameraShake(level(), position(), 10F, 0.15F, 5, 5);
                return false;
            }
        }
        return super.hurt(source, amount);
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
    private boolean lastAttackWasRight = false;
    @Override
    public void tick() {
        super.tick();
        if (beam_cooldown > 0) beam_cooldown--;
        if (smash_cooldown > 0) smash_cooldown--;
        if (punch_cooldown > 0) punch_cooldown--;
        if (gun_cooldown > 0) gun_cooldown--;
        if (parry_cooldown > 0) parry_cooldown--;
    }
    @Override
    public void aiStep() {
        super.aiStep();
        if (this.getAttackState() == 1) {
            if(this.attackTicks >= 15 && this.attackTicks <= 19) {
                LivingEntity target = this.getTarget();
                float dist = target != null ? (float) this.distanceTo(target) : 0;
                YyyUtil.pounce(this, this.attackTicks, 15, 5, true, 1.0F, dist);
            }
            if (this.attackTicks == 20) {
                this.setDeltaMovement(0, this.getDeltaMovement().y, 0);
                AreaAttack(4.5f, 5, 120, 15F, 0, 0, 0.2F, false);
            }
        }
        if (this.getAttackState() == 3) {
            if(this.attackTicks >= 10 && this.attackTicks <= 15) {
                LivingEntity target = this.getTarget();
                float dist = target != null ? (float) this.distanceTo(target) : 0;
                YyyUtil.pounce(this, this.attackTicks, 10, 6, true, 4.0F, dist);
                if (this.attackTicks == 15) {
                    CameraShake.cameraShake(level(), this.position(), 16F, 0.2F, 5, 5);
                    AreaAttack(5f, 4, 90, 16.5F, 0, 0, 0.2F, true);
                }
            }
            if (this.attackTicks == 17) {
                this.setDeltaMovement(0, this.getDeltaMovement().y, 0);
            }
        }
        if (this.getAttackState() == 4) {
            if(this.attackTicks >= 10 && this.attackTicks <= 19) {
                LivingEntity target = this.getTarget();
                float dist = target != null ? (float) this.distanceTo(target) : 0;
                YyyUtil.pounce(this, this.attackTicks, 10, 10, true, 2.0F, dist);
                if (this.attackTicks == 18) {
                    CameraShake.cameraShake(level(), this.position(), 10F, 0.1F, 5, 10);
                    AreaAttack(5.5f, 5, 135, 18F, 0, 100, 0.0F, true);
                }
            }
            if (this.attackTicks == 20) {
                this.setDeltaMovement(0, this.getDeltaMovement().y, 0);
            }
        }
        if (this.getAttackState() == 2) {
            if (this.attackTicks == 20) {
                CameraShake.cameraShake(level(), this.position(), 24.0F, 0.4F, 3, 17);
                float f  = Mth.cos(yBodyRot * ((float) Math.PI / 180F));
                float f1 = Mth.sin(yBodyRot * ((float) Math.PI / 180F));
                double theta = (yBodyRot) * (Math.PI / 180);
                theta += Math.PI / 2;
                double vecX = Math.cos(theta);
                double vecZ = Math.sin(theta);
                float vec = 0;
                float offset = 0;
                double spawnX = getX() + vec * vecX + f * offset;
                double spawnY = this.getY();
                double spawnZ = getZ() + vec * vecZ + f1 * offset;
                LivingEntity entity = this;
                BanesatBeamEntity energyBeamEntity = new BanesatBeamEntity(
                        ModEntities.BANESAT_BEAM.get(),
                        entity.level(),
                        entity,
                        spawnX, getY() + 3.9, spawnZ,
                        (float) ((entity.yHeadRot + 90) * Math.PI / 180),
                        (float) (-entity.getXRot() * Math.PI / 180),
                        15,
                        12,
                        0 );
                entity.level().addFreshEntity(energyBeamEntity);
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
        this.goalSelector.addGoal(5, new CustomAttackGoal(this, 0, 1, 0, 31, 15, 4.5F) {
            @Override
            public boolean canUse() {
                return super.canUse() && BanesatEntity.this.getRandom().nextFloat() * 100.0F < 30f;
            }
            @Override
            public void start() {
                super.start();
                String animName = lastAttackWasRight ? "leftattack" : "rightattack";
                lastAttackWasRight = !lastAttackWasRight;
                BanesatEntity.this.triggerAnim("attack_c", animName);
            }
            @Override
            public void stop() {
                super.stop();
            }
        });
        this.goalSelector.addGoal(4, new CustomAttackGoal(this, 0, 3, 0, 30, 10, 6.0F) {
            @Override
            public boolean canUse() {
                return super.canUse() && BanesatEntity.this.getRandom().nextFloat() * 100.0F < 50f && BanesatEntity.this.smash_cooldown <= 0;
            }
            @Override
            public void start() {
                super.start();
                BanesatEntity.this.triggerAnim("attack_c", "smash");
            }
            @Override
            public void stop() {
                super.stop();
                BanesatEntity.this.smash_cooldown = SMASH_COOLDOWN;
            }
        });
        this.goalSelector.addGoal(4, new CustomAttackGoal(this, 0, 4, 0, 33, 9, 6.5F) {
            @Override
            public boolean canUse() {
                return super.canUse() && BanesatEntity.this.getRandom().nextFloat() * 100.0F < 50f && BanesatEntity.this.punch_cooldown <= 0;
            }
            @Override
            public void start() {
                super.start();
                BanesatEntity.this.triggerAnim("attack_c", "punch");
            }
            @Override
            public void stop() {
                super.stop();
                BanesatEntity.this.punch_cooldown = PUNCH_COOLDOWN;
            }
        });
        this.goalSelector.addGoal(4, new CustomAttackGoal(this, 0, 2, 0, 45, 16, 20F) {
            @Override
            public boolean canUse() {
                return super.canUse() && BanesatEntity.this.getRandom().nextFloat() * 100.0F < 40f && BanesatEntity.this.beam_cooldown <= 0 && entity.distanceTo(getTarget()) >= 5F;
            }
            @Override
            public void start() {
                super.start();
                BanesatEntity.this.triggerAnim("attack_c", "beam");
            }
            @Override
            public void tick() {
                LivingEntity target = entity.getTarget();
                if(target !=null){
                    boolean flag = entity.attackTicks < attackseetick;
                    if(flag){
                        entity.getLookControl().setLookAt(target,  30.0F, 30.0F);
                        entity.lookAt(target, 30.0F, 30.0F);
                    }else{
                        entity.getLookControl().setLookAt(target,0F, 30.0F);
                        entity.setYRot(entity.yRotO);
                    }
                }else{
                    entity.setYRot(entity.yRotO);
                    entity.setXRot(entity.xRotO);
                }
                this.entity.getNavigation().stop();
            }
            @Override
            public void stop() {
                super.stop();
                BanesatEntity.this.beam_cooldown = BEAM_COOLDOWN;
            }
        });
        this.goalSelector.addGoal(4, new CustomAttackGoal(this, 0, 5, 0, 35, 10, 20F) {
            @Override
            public boolean canUse() {
                return super.canUse() && BanesatEntity.this.getRandom().nextFloat() * 100.0F < 30f && BanesatEntity.this.gun_cooldown <= 0 && entity.distanceTo(getTarget()) >= 5F;
            }
            @Override
            public void start() {
                super.start();
                BanesatEntity.this.triggerAnim("attack_c", "gun");
            }
            @Override
            public void stop() {
                super.stop();
                BanesatEntity.this.gun_cooldown = GUN_COOLDOWN;
            }
        });
        this.goalSelector.addGoal(4, new CustomStateGoal(this, 6, 6, 0, 40, 0) {
            @Override
            public boolean canUse() {
                return super.canUse() && BanesatEntity.this.parry_cooldown <= 0;
            }
            @Override
            public void start() {
                super.start();
                BanesatEntity.this.triggerAnim("attack_c", "parry");
            }
            @Override
            public void stop() {
                super.stop();
                hasParried = false;
                BanesatEntity.this.parry_cooldown = PARRY_COOLDOWN;
            }
        });
    }
    //方法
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

                        if (knockback) {
                            launch(entityHit);
                        }
                    }
                }
            }
        }
    }
    //    private void launch(Entity entityHit) {
//        double d0 = entityHit.getX() - this.getX();
//        double d1 = entityHit.getZ() - this.getZ();
//        double d2 = Math.max(Math.sqrt(d0 * d0 + d1 * d1), 0.001D);
//        entityHit.push(d0 / d2 * 0.75D, 0.2D, d1 / d2 * 0.75D);//固定击退(不过有bug，玩家移动时被攻击还是会飞很高），下面那个是比例击退，近大远小
//    }
    private void launch(Entity entityHit) {
        double deltaX = 2*(entityHit.getX() - this.getX());
        double deltaZ = 2*(entityHit.getZ() - this.getZ());
        double distanceSquared = Math.max(deltaX * deltaX + deltaZ * deltaZ, 0.25);//最后数值控制击退最大倍率，成反比,默认0.001
        float multiplier = 0.75F;
        entityHit.push(deltaX / distanceSquared * (double) multiplier, 0.2, deltaZ / distanceSquared * (double) multiplier);
    }
    //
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
