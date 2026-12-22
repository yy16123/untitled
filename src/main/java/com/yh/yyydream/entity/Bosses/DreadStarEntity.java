package com.yh.yyydream.entity.Bosses;

import com.yh.yyydream.Config;
import com.yh.yyydream.Yyydream;
import com.yh.yyydream.client.particle.RingParticleOptions;
import com.yh.yyydream.entity.AI.CustomAttackGoal;
import com.yh.yyydream.entity.AI.CustomMoveGoal;
import com.yh.yyydream.entity.AI.CustomStateGoal;
import com.yh.yyydream.entity.others.CMBossInfoServer;
import com.yh.yyydream.entity.projectile.DreadstarBombEntity;
import com.yh.yyydream.entity.projectile.DreadstarBulletEntity;
import com.yh.yyydream.entity.projectile.DreadstarMeteorEntity;
import com.yh.yyydream.init.ModEffects;
import com.yh.yyydream.init.ModEntities;
import com.yh.yyydream.init.ModParticle;
import com.yh.yyydream.util.*;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.BossEvent;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.control.BodyRotationControl;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.chat.Component;

import javax.annotation.Nullable;
import java.util.EnumSet;
import java.util.List;
import java.util.Optional;

public class DreadStarEntity extends BossMonster {
    public DreadStarEntity(EntityType entity, Level level) {
        super(entity, level);
        this.xpReward = 500;
        this.setMaxUpStep(2.5F);
        this.setIsAwaken(false);
    }
    public AnimationState idleAnimationState = new AnimationState();
    public AnimationState walkAnimationState = new AnimationState();
    public AnimationState sleepAnimationState = new AnimationState();
    public AnimationState awakenAnimationState = new AnimationState();
    public AnimationState rightattackAnimationState = new AnimationState();
    public AnimationState leftattackAnimationState = new AnimationState();
    public AnimationState rightattackweakAnimationState = new AnimationState();
    public AnimationState leftattackweakAnimationState = new AnimationState();
    public AnimationState earthquakeAnimationState = new AnimationState();
    public AnimationState beatbeginAnimationState = new AnimationState();
    public AnimationState headbeamAnimationState = new AnimationState();
    public AnimationState shootAnimationState = new AnimationState();
    public AnimationState bombAnimationState = new AnimationState();
    public AnimationState footAnimationState = new AnimationState();
    public AnimationState doubleswingAnimationState = new AnimationState();
    public AnimationState beatloopAnimationState = new AnimationState();
    public AnimationState beatfailAnimationState = new AnimationState();
    public AnimationState beatsuccessAnimationState = new AnimationState();
    public AnimationState punchAnimationState = new AnimationState();
    public AnimationState jumpAnimationState = new AnimationState();
    public AnimationState phaseAnimationState = new AnimationState();
    public AnimationState deathAnimationState = new AnimationState();

    public AnimationState getAnimationState(String input) {
        switch (input) {
            case "idle":            return this.idleAnimationState;
            case "walk":            return this.walkAnimationState;
            case "sleep":           return this.sleepAnimationState;
            case "awaken":          return this.awakenAnimationState;
            case "attackright":     return this.rightattackAnimationState;
            case "attackleft":      return this.leftattackAnimationState;
            case "attack2right": return this.rightattackweakAnimationState;
            case "attack2left":  return this.leftattackweakAnimationState;
            case "earthquake":      return this.earthquakeAnimationState;
            case "beatbegin":       return this.beatbeginAnimationState;
            case "headbeam":        return this.headbeamAnimationState;
            case "shoot":           return this.shootAnimationState;
            case "bomb":            return this.bombAnimationState;
            case "foot":            return this.footAnimationState;
            case "doubleswing":     return this.doubleswingAnimationState;
            case "beatloop":        return this.beatloopAnimationState;
            case "beatfail":        return this.beatfailAnimationState;
            case "beatsuccess":     return this.beatsuccessAnimationState;
            case "punch":           return this.punchAnimationState;
            case "jump":            return this.jumpAnimationState;
            case "phase":           return this.phaseAnimationState;
            case "death":           return this.deathAnimationState;
            default:                return new AnimationState();
        }
    }
    public int getAttackRandom() {
        return this.entityData.get(ATTACKRANDOM);
    }
    public float awakenFade = 0.0F;
    public float prevAwakenFade = 0.0F;
    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> p_21104_) {
        if (ATTACK_STATE.equals(p_21104_)) {
            switch (this.getAttackState()) {
                case 0 -> this.stopAllAnimationStates();
                case 2 -> {
                    this.stopAllAnimationStates();
                    this.earthquakeAnimationState.startIfStopped(this.tickCount);
                }
                case 3 -> {
                    this.stopAllAnimationStates();
                    switch (this.getAttackRandom()) {
                        case 1 -> this.leftattackAnimationState.startIfStopped(this.tickCount);
                        case 2 -> this.rightattackweakAnimationState.startIfStopped(this.tickCount);
                        case 3 -> this.leftattackweakAnimationState.startIfStopped(this.tickCount);
                        default -> this.rightattackAnimationState.startIfStopped(this.tickCount);
                    }
                }
                case 4 -> {
                    this.stopAllAnimationStates();
                    this.beatbeginAnimationState.startIfStopped(this.tickCount);
                }
                case 5 -> {
                    this.stopAllAnimationStates();
                    this.headbeamAnimationState.startIfStopped(this.tickCount);
                }
                case 6 -> {
                    this.stopAllAnimationStates();
                    this.shootAnimationState.startIfStopped(this.tickCount);
                }
                case 7 -> {
                    this.stopAllAnimationStates();
                    this.bombAnimationState.startIfStopped(this.tickCount);
                }
                case 8 -> {
                    this.stopAllAnimationStates();
                    this.footAnimationState.startIfStopped(this.tickCount);
                }
                case 9 -> {
                    this.stopAllAnimationStates();
                    this.doubleswingAnimationState.startIfStopped(this.tickCount);
                }
                case 10 -> {
                    this.stopAllAnimationStates();
                    this.beatloopAnimationState.startIfStopped(this.tickCount);
                }
                case 11 -> {
                    this.stopAllAnimationStates();
                    this.beatfailAnimationState.startIfStopped(this.tickCount);
                }
                case 12 -> {
                    this.stopAllAnimationStates();
                    this.beatsuccessAnimationState.startIfStopped(this.tickCount);
                }
                case 13 -> {
                    this.stopAllAnimationStates();
                    this.punchAnimationState.startIfStopped(this.tickCount);
                }
                case 14 -> {
                    this.stopAllAnimationStates();
                    this.jumpAnimationState.startIfStopped(this.tickCount);
                }
                case 50 -> {
                    this.stopAllAnimationStates();
                    this.phaseAnimationState.startIfStopped(this.tickCount);
                }
                case 100 -> {
                    this.stopAllAnimationStates();
                    this.deathAnimationState.startIfStopped(this.tickCount);
                }
            }
        }
        super.onSyncedDataUpdated(p_21104_);
    }

    public void stopAllAnimationStates() {
        this.sleepAnimationState.stop();
        this.awakenAnimationState.stop();
        this.rightattackAnimationState.stop();
        this.leftattackAnimationState.stop();
        this.rightattackweakAnimationState.stop();
        this.leftattackweakAnimationState.stop();
        this.earthquakeAnimationState.stop();
        this.beatbeginAnimationState.stop();
        this.headbeamAnimationState.stop();
        this.shootAnimationState.stop();
        this.bombAnimationState.stop();
        this.footAnimationState.stop();
        this.doubleswingAnimationState.stop();
        this.beatloopAnimationState.stop();
        this.beatfailAnimationState.stop();
        this.beatsuccessAnimationState.stop();
        this.punchAnimationState.stop();
        this.jumpAnimationState.stop();
        this.phaseAnimationState.stop();
        this.deathAnimationState.stop();
    }
    private final CMBossInfoServer bossInfo = new CMBossInfoServer(this.getDisplayName(), BossEvent.BossBarColor.PURPLE, false, 0);
    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 500)
                .add(Attributes.FOLLOW_RANGE, 64.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.3F)
                .add(Attributes.ATTACK_DAMAGE, 1)
                .add(Attributes.ARMOR, 10)
                .add(Attributes.ARMOR_TOUGHNESS, 5)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0);
    }
    @Override
    public boolean isInvulnerableTo(DamageSource source) {
        return source.is(DamageTypes.IN_WALL)  || super.isInvulnerableTo(source);
    }
    @Override
    public boolean canBeAffected(MobEffectInstance p_31495_) {
        return p_31495_.getEffect() != MobEffects.POISON
                && p_31495_.getEffect() != ModEffects.EFFECTMOLECULAR_DESTRUCTION.get()
                && p_31495_.getEffect() != MobEffects.WITHER
                && p_31495_.getEffect() != MobEffects.WEAKNESS
                && p_31495_.getEffect() != MobEffects.LEVITATION
                && super.canBeAffected(p_31495_);
    }
    public boolean causeFallDamage(float p_148711_, float p_148712_, DamageSource p_148713_) {
        return false;
    }
    @Override
    protected float getNatureRegen() {
        return 20.0F;
    }
    @Override
    public boolean fireImmune() {
        return true;
    }
    @Override
    protected int decreaseAirSupply(int air) {
        return air;
    }
    @Override
    protected boolean isAffectedByFluids() {
        return false;
    }
    public boolean isPushable() {
        return false;
    }
    @Override
    public int deathtimer(){
        return 60;
    }
    @Override
    public void die(DamageSource damageSource) {
        super.die(damageSource);
        this.setAttackState(100);
    }
    @Override
    protected BodyRotationControl createBodyControl() {
        return new YDBodyRotationControl(this);
    }
    public float DamageCap() {
        return (float) Config.dreadStarDamageCap;
    }
    @Nullable
    public LivingEntity getControllingPassenger() {
        return null;
    }
    public boolean shouldRiderSit() {
        return false;
    }
    public boolean canBeCollidedWith() {
        return this.isAlive() && this.getAttackState() != 10 && this.getAttackState() != 11 && this.getAttackState() != 12 && this.getAttackState() != 14;
    }
    public float getAwakenFade(float partialTick) {
        return Mth.lerp(partialTick, this.prevAwakenFade, this.awakenFade);
    }
    //激光发射点
    public Vec3 getBeamShootFrom(float partialTicks) {
        Vec3 localOffset = new Vec3(0, 5.4F * getScale(), 3.5F);
        float yawRad = (float) Math.toRadians(-this.yBodyRot);
        Vec3 worldOffset = localOffset.yRot(yawRad);
        return this.getPosition(partialTicks).add(worldOffset);
    }
    public Vec3 beamServerTarget;
    private boolean beat;
    private boolean grounddamage = false;
    private int rage = 0;
    private static final int MAX_RAGE = 20;
    public boolean isPhase() {
        return this.getHealth() <= this.getMaxHealth() * 0.5F;
    }
    private int skill_cooldown = 0;
    private int beat_cooldown = 0;
    private int headbeam_cooldown = 0;
    private int shoot_cooldown = 0;
    private int bomb_cooldown;
    private int foot_cooldown;
    private int swing_cooldown;
    private int punch_cooldown;
    private int jump_cooldown;
    public static final int SKILL_COOLDOWN = 100;
    public static final int BEAT_COOLDOWN = 220;
    public static final int HEADBEAM_COOLDOWN = 300;
    public static final int SHOOT_COOLDOWN = 200;
    public static final int BOMB_COOLDOWN = 160;
    public static final int FOOT_COOLDOWN = 200;
    public static final int SWING_COOLDOWN = 200;
    public static final int PUNCH_COOLDOWN = 180;
    public static final int JUMP_COOLDOWN = 120;
    private static final EntityDataAccessor<Boolean> IS_FIRING = SynchedEntityData.defineId(DreadStarEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Optional<Vec3>> BEAM_END_POS =
            SynchedEntityData.defineId(DreadStarEntity.class,
                    (EntityDataSerializer<Optional<Vec3>>) Yyydream.OPTIONAL_VEC3_SERIALIZER.get());
    public void setAttackRandom(int number) { entityData.set(ATTACKRANDOM, number); }
    private static final EntityDataAccessor<Boolean> IS_AWAKEN = SynchedEntityData.defineId(DreadStarEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> ATTACKRANDOM = SynchedEntityData.defineId(DreadStarEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> IS_PHASE = SynchedEntityData.defineId(DreadStarEntity.class, EntityDataSerializers.BOOLEAN);
    public static final int MAX_AWAKEN_PROGRESS = 40;
    public float deactivateProgress;
    public float prevDeactivateProgress;
    public boolean getIsAwaken() {
        return this.entityData.get(IS_AWAKEN);
    }
    protected PathNavigation createNavigation(Level worldIn) {
        return new PathGround(this, worldIn);
    }

    @Override
    public void tick() {
        super.tick();
        if (skill_cooldown > 0) skill_cooldown--;
        if (beat_cooldown > 0) beat_cooldown--;
        if (headbeam_cooldown > 0) headbeam_cooldown--;
        if (shoot_cooldown > 0) shoot_cooldown--;
        if (bomb_cooldown > 0) bomb_cooldown--;
        if (foot_cooldown > 0) foot_cooldown--;
        if (swing_cooldown > 0) swing_cooldown--;
        if (jump_cooldown > 0) jump_cooldown--;
        if (punch_cooldown > 0) punch_cooldown--;
        if (!this.level().isClientSide()) {
            this.bossInfo.setProgress(this.getHealth() / this.getMaxHealth());
        }
        if (this.level().isClientSide()) {
            this.awakenAnimationState.animateWhen(this.getIsAwaken() && this.deactivateProgress > 0, this.tickCount);
            this.idleAnimationState.animateWhen(
                    this.getAttackState() == 0 && this.getIsAwaken() && this.deactivateProgress <= 0,
                    this.tickCount);
            this.prevAwakenFade = this.awakenFade;
            if (!this.getIsAwaken()) {
                this.awakenFade = 0.0F;
            } else if (this.awakenFade < 1.0F) {
                this.awakenFade = Mth.clamp(this.awakenFade + 1.0F / 28.0F, 0.0F, 1.0F);
            }
        }
        this.prevDeactivateProgress = this.deactivateProgress;
        if (!getIsAwaken()) {
            this.deactivateProgress = MAX_AWAKEN_PROGRESS;
            this.prevDeactivateProgress = MAX_AWAKEN_PROGRESS;
        }
        if (getIsAwaken() && this.deactivateProgress > 0) {
            this.deactivateProgress--;
        }
        if (!this.level().isClientSide()) {
            if(!this.getIsAwaken())  {
                LivingEntity target = DreadStarEntity.this.getTarget();
                boolean hasTarget = target != null && target.isAlive()
                        && this.distanceToSqr(target) < 255.0D
                        && this.getSensing().hasLineOfSight(target);
                if (hasTarget) {
                    this.setIsAwaken(true);
                }
            }
        }
        if (!this.getPassengers().isEmpty() && this.getPassengers().get(0).isShiftKeyDown() && (this.getAttackState() == 12 || this.getAttackState() == 10 ) ) {
            this.getPassengers().get(0).setShiftKeyDown(false);
        }
    }
    @Override
    public void aiStep() {
        super.aiStep();
        if (!this.getPassengers().isEmpty()
                && (this.getAttackState() == 10 || this.getAttackState() == 11 || this.getAttackState() == 12)) {
            this.setYRot(this.yRotO);
            this.setYBodyRot(this.yRotO);
            this.setYHeadRot(this.yRotO);
        }
        if (this.isFiring()) {
            if (level().isClientSide) {
                Vec3 endBeamPos = getBeamEndPosition();
                if (endBeamPos != null && attackTicks % 3 == 0) {
                    level().addAlwaysVisibleParticle(
                            ModParticle.DREADSTAR_EXPLOSION.get(), endBeamPos.x, endBeamPos.y, endBeamPos.z, 0, 0, 0
                    );
                }
            } else {
                LivingEntity target = this.getTarget();
                if (target != null && target.isAlive()) {
                    Vec3 currentTargetPos = target.position();
                    if (beamServerTarget == null) {
                        beamServerTarget = currentTargetPos;
                    } else {
                        // 平滑移向目标当前位置（避免瞬移，但保持追踪）
                        float value = (this.attackTicks <= 23) ? 0.20F : 0.13F;
                        beamServerTarget = beamServerTarget.lerp(currentTargetPos, value);
                    }
                } else if (beamServerTarget == null) {
                    // 无目标时保持当前方向（或默认前方）
                    beamServerTarget = getBeamShootFrom(1.0F).add(this.getLookAngle().scale(10));
                }

                // 2. 每 tick 强制转向（覆盖其他 AI）
                if (beamServerTarget != null) {
                    this.lookAt(EntityAnchorArgument.Anchor.EYES, beamServerTarget);
                }
                // 服务端：射线检测 + 伤害实体
                if (beamServerTarget != null) {
                    Vec3 from = getBeamShootFrom(1.0F);
                    Vec3 to = from.add(beamServerTarget.subtract(from).normalize().scale(80F));
                    this.setBeamEndPosition(level().clip(new ClipContext(from, to, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this)).getLocation());
                }
                Vec3 endBeamPos = getBeamEndPosition();
                if (endBeamPos != null && attackTicks % 3 == 0) {
                    Vec3 start = getBeamShootFrom(1.0F);
                    Vec3 viewVec = endBeamPos.subtract(start).normalize();
                    double totalLength = start.distanceTo(endBeamPos);
                    float step = 5F;

                    for (double d = step; d <= totalLength; d += step) {
                        Vec3 point = start.add(viewVec.scale(d));
                        this.BeamHurt(point, 1.4F, 15.0F, 1.0F, false);
                    }
                    this.BeamHurt(endBeamPos, 1.4F, 15.0F, 1.0F, false);
                }
            }
        }
        if (!level().isClientSide() && !this.getPassengers().isEmpty()) {
            Entity passenger = this.getPassengers().get(0);
            if (passenger instanceof Player player && player.isCreative()) {
                passenger.stopRiding();
            }
        }
        if (level().isClientSide()) {
            if (this.getAttackState() == 8) {
                if (this.attackTicks == 20) {
                    Makeparticle(1.8F,-1.2F, 20, 255, 255, 255, 1.0F, 20f);
                    Makeparticleconstant(3.8F,-0.4F, 19, 198, 21, 219, 0.8F, 22f);
                    Makeparticleblock(3.8F, -0.4F);
                    Makeparticleconstant(7.3F,-0.4F, 22, 198, 21, 219, 0.9F, 28f);
                    Makeparticleblock(7.3F, -0.4F);
                }
                if (this.attackTicks == 21) {
                    Makeparticleconstant(10.8F,-0.4F, 25, 198, 21, 219, 1.0F, 34f);
                    Makeparticleblock(10.8F, -0.4F);
                }
            }
            if (this.getAttackState() == 2) {
                if (this.attackTicks == 19) {
                    Makeparticle(6.45F,2.78F, 40, 255, 255, 255, 1.0F, 33f);
                    Makeparticle(6.45F,-2.78F, 40, 255, 255, 255, 1.0F, 33f);
                    Makeparticleblock(6.45F, -2.78F);
                    Makeparticleblock(6.45F, 2.78F);
                }
            }
            if (this.getAttackState() == 100) {
                if (this.attackTicks == 36) {
                    Makeparticle(0.0F,0.0F, 30, 255, 255, 255, 0.3F, 90f);
                }
            }
            if (this.getAttackState() == 12) {
                if (this.attackTicks == 24) {
                    Makeparticle(5.4F,1.7F, 25, 255, 255, 255, 1.0F, 35f);
                }
                if (this.attackTicks == 39) {
                    Makeparticle(5.0F,1.4F, 30, 255, 255, 255, 1.0F, 40f);
                }
                if (this.attackTicks == 58) {
                    Makeparticle(4.7F,1.0F, 35, 255, 255, 255, 1.0F, 45f);
                }
            }
            if (this.getAttackState() == 5) {
                if (this.attackTicks == 2) {
                    Makeparticleconstant(0, 0, 33, 198,21,219, 0.7F, 80f);
                }
                if (this.attackTicks == 8) {
                    Makeparticleconstant(0, 0, 33, 198,21,219, 0.7F, 92f);
                }
                if (this.attackTicks == 14) {
                    Makeparticleconstant(0, 0, 34, 198,21,219, 0.7F, 104f);
                }
            }
            if (this.getAttackState() == 6) {
                if (this.attackTicks >= 20 && this.attackTicks <= 77) {
                    Vec3 forward = this.getLookAngle();
                    Vec3 left = new Vec3(forward.z, 0, -forward.x); // 水平向左

                    double spawnX = this.getX() + forward.x * 4.9 + left.x * 3.2;
                    double spawnY = this.getY() + 3.45;
                    double spawnZ = this.getZ() + forward.z * 4.9 + left.z * 3.2;
                    if (attackTicks % 3 == 0) {
                        this.level().addParticle(ModParticle.DREADSTAR_GUN_SHOOT.get(), spawnX, spawnY, spawnZ, 0.0D, 0.0D, 0.0D);
                    }
                    this.setYBodyRot(this.getYHeadRot());
                }
            }
        }
        if (!level().isClientSide()) {
            if (this.getAttackState() == 9) {
                if (this.attackTicks >=15 && this.attackTicks <=28) {
                    if (net.minecraftforge.event.ForgeEventFactory.getMobGriefingEvent(this.level(), this)) {
                        BlockBreaking();
                    }
                }
                if (this.attackTicks >38 && this.attackTicks <=55) {
                    if (net.minecraftforge.event.ForgeEventFactory.getMobGriefingEvent(this.level(), this)) {
                        BlockBreaking();
                    }
                }
            }
            if (this.getAttackState() == 14 && this.getTarget() != null) {
                LivingEntity target = this.getTarget();
                if (this.attackTicks == 0) {
                    double dx = target.getX() - this.getX();
                    double dz = target.getZ() - this.getZ();
                    double totalDist = Math.sqrt(dx * dx + dz * dz);
                    Vec3 dir = new Vec3(dx, 0, dz).normalize();

                    double upSpeed = 1.6 -(attackTicks - 1) *0.35;
                    double horizSpeed = (totalDist * 0.1);
                    this.setDeltaMovement(dir.x * horizSpeed, upSpeed, dir.z * horizSpeed);
                    grounddamage = false;
                }
                if (this.attackTicks >= 21 && this.attackTicks <= 26 && !this.onGround()) {
                    Vec3 forward = this.getLookAngle();
                    double dx = target.getX() - this.getX();
                    double dz = target.getZ() - this.getZ();
                    double totalDist = Math.sqrt(dx * dx + dz * dz);

                    double downSpeed = -6.1 -(attackTicks - 21) *0.3;
                    double horizSpeed = totalDist * 0.25;
                    this.setDeltaMovement(forward.x * horizSpeed, downSpeed, forward.z * horizSpeed);
                }
                if (this.attackTicks >= 25 && this.onGround() && !grounddamage) {
                    this.setDeltaMovement(0,0,0);
                }
                if (this.attackTicks >= 28 && this.onGround() && !grounddamage) {
                    grounddamage = true;
                    this.setDeltaMovement(0,0,0);
                    CameraShake.cameraShake(level(), this.position(), 12.0F, 0.4F, 0, 30);
                    jumpattack();
                    float f = Mth.cos(this.yBodyRot * ((float) Math.PI / 180F));
                    float f1 = Mth.sin(this.yBodyRot * ((float) Math.PI / 180F));
                    double pos = (this.yBodyRot) * (Math.PI / 180);
                    pos += Math.PI / 2;
                    double vecX = Math.cos(pos);
                    double vecZ = Math.sin(pos);
                    for (int i = 0; i < 8; ++i) {
                        double vec = 3.8;
                        double math = -0.7D;
                        DreadstarMeteorEntity bomb = new DreadstarMeteorEntity(ModEntities.DREADSTAR_METEOR.get(), this.level(), this);
                        bomb.setPosRaw(this.getX() + vec * vecX + f * math,
                                this.getY(0.05),
                                this.getZ() + vec * vecZ + f1 * math);


                        float angle = this.yBodyRot + (i * 45);
                        double rad = Math.toRadians(angle);
                        double vx = Math.cos(rad);
                        double vz = Math.sin(rad);
                        bomb.shoot(vx,  0.75D, vz, 1.0F, 0);
                        this.level().addFreshEntity(bomb);
                    }
                    if (this.level() instanceof ServerLevel serverLevel) {
                        double vec = 5.2;
                        double math = -1.2D;
                        serverLevel.sendParticles(ModParticle.DREADSTAR_JUMP_HIT.get(), this.getX() + vec * vecX + f * math, this.getY()+0.5,this.getZ() + vec * vecZ + f1 * math, 1, 0, 0, 0, 0);
                    }
                }
            }
            if (this.getAttackState() == 6) {
                if (this.attackTicks >= 20 && this.attackTicks <= 77) {
                    int bulletCount = (this.getIsPhase() && this.random.nextFloat() < 0.4F) ? 2 : 1;
                    for (int i = 0; i < bulletCount; i++) {
                        LivingEntity target = this.getTarget();
                        if(target != null) {
                            this.getLookControl().setLookAt(target, 155.0F, 155.0F);
                            this.lookAt(target, 145.0F, 145.0F);
                        }
                        float randomSpeed = 0.1F + random.nextFloat() * 0.5F; // 0.1~0.6

                        DreadstarBulletEntity projectile = new DreadstarBulletEntity(
                                ModEntities.DREADSTAR_BULLET.get(), level(), 10
                        );
                        projectile.setOwner(this);

                        Vec3 forward = this.getLookAngle();
                        Vec3 left = new Vec3(forward.z, 0, -forward.x); // 水平向左

                        double spawnX = this.getX() + forward.x * 4.1 + left.x * 3.2;
                        double spawnY = this.getY() + 3.1;
                        double spawnZ = this.getZ() + forward.z * 4.1 + left.z * 3.2;
                        projectile.setPos(spawnX, spawnY, spawnZ);

                        float yawOffset = (float) (random.nextInt(11) - 5);
                        float pitchOffset = (float) (random.nextInt(7) - 3);
                        float yaw = this.getYRot() +15 + yawOffset;
                        float pitch = this.getXRot() + pitchOffset -14.0F;

                        float speed = 1.15F + randomSpeed;
                        float inaccuracy = 0.3F;

                        projectile.shootFromRotation(this, pitch, yaw, 0.0F, speed, inaccuracy);
                        level().addFreshEntity(projectile);
                    }
                }
            }
            if (this.getAttackState() == 5) {
                if (this.attackTicks == 21) {
                    this.setFiring(true);
                    this.beamServerTarget = createInitialBeamVec();
                    this.lookAt(EntityAnchorArgument.Anchor.EYES, beamServerTarget);
                }
                if (this.attackTicks == 120) {
                    this.setFiring(false);
                    this.beamServerTarget = null;
                    this.setBeamEndPosition(null);
                }
            }
            if (this.getAttackState() == 13) {
                if (this.attackTicks == 20) {
                    AreaAttack(4.5f, 5, 90, 20F, 0, 0, 0.2F, true);
                    CameraShake.cameraShake(level(), this.position(), 8.0F, 0.4F, 5, 15);
                }
            }
            if (this.getAttackState() == 3) {
                if (this.attackTicks == 15) {
                    AreaAttack(5.0f, 5, 90, 16F, 0, 0, 0.3F, false);
                }
            }
            if (this.getAttackState() == 8) {
                if (this.attackTicks == 21) {
                    AreaAttack(16.0f, 4, 45, 18F, 0, 60, 0.6F, false);
                    CameraShake.cameraShake(level(), this.position(), 20.0F, 0.6F, 0, 20);
                }
            }
            if (this.getAttackState() == 9) {
                if (this.attackTicks == 20) {
                    AreaAttack(4.5f, 5, 90, 15F, 0, 0, 0.2F, false);
                    CameraShake.cameraShake(level(), this.position(), 12.0F, 0.3F, 0, 25);
                }
                if (this.attackTicks == 46) {
                    AreaAttack(5.5f, 7, 90, 25F, 0, 60, 0.3F, false);
                    CameraShake.cameraShake(level(), this.position(), 16.0F, 0.5F, 0, 30);
                }
            }
            if (this.getAttackState() == 10) {
                if (this.attackTicks == 2) {
                    BeatAttack(-0.030D, 0.5D, 4.5);
                }
                if (this.attackTicks == 4) {
                    this.setAttackState(this.beat ? 12 : 11);
                    this.beat = false;
                }
            }
            if (this.getAttackState() == 2) {
                if (this.attackTicks == 20) {
                    EarthQuake(6.5D);
                    CameraShake.cameraShake(level(), this.position(), 25.0F, 0.3F, 0, 20);
                }
            }
            if (this.getAttackState() == 100) {
                if (this.attackTicks == 36) {
                    CameraShake.cameraShake(level(), this.position(), 25.0F, 0.3F, 0, 40);
                }
            }
            if (this.getAttackState() == 12) {
                if (this.attackTicks == 24) {
                    if (!this.getPassengers().isEmpty()) {
                        Entity passenger = this.getPassengers().get(0);
                        if (passenger instanceof LivingEntity target) {
                            float damage = (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE) * 14;
                            target.hurt(this.damageSources().mobAttack(this), damage);
                        }
                    }
                    CameraShake.cameraShake(level(), this.position(), 25.0F, 0.2F, 0, 15);
                }
                if (this.attackTicks == 39) {
                    if (!this.getPassengers().isEmpty()) {
                        Entity passenger = this.getPassengers().get(0);
                        if (passenger instanceof LivingEntity target) {
                            float baseDamage = (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE) * 18;
                            float percent = (this.getIsPhase() ? 0.05f : 0.02f) * target.getMaxHealth();
                            percent = Math.min(percent, baseDamage);
                            float damage = baseDamage + percent;
                            target.hurt(this.damageSources().mobAttack(this), damage);
                        }
                    }
                    CameraShake.cameraShake(level(), this.position(), 25.0F, 0.3F, 0, 20);
                }
                if (this.attackTicks == 58) {
                    if (!this.getPassengers().isEmpty()) {
                        Entity passenger = this.getPassengers().get(0);
                        if (passenger instanceof LivingEntity target) {
                            float baseDamage = (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE) * 22;
                            float percent = (this.getIsPhase() ? 0.08f : 0.05f) * target.getMaxHealth();
                            percent = Math.min(percent, baseDamage);
                            float damage = baseDamage + percent;
                            target.hurt(this.damageSources().mobAttack(this), damage);
                        }
                    }
                    CameraShake.cameraShake(level(), this.position(), 25.0F, 0.5F, 0, 35);
                }
            }
        }
    }
    public boolean BeamHurt(Vec3 center, float radius, float damageAmount, float knockbackAmount, boolean stretchY) {
        // 构建范围 AABB
        AABB aabb = new AABB(center.subtract(radius, radius, radius), center.add(radius, radius, radius));
        if (stretchY) {
            aabb = aabb.setMinY(this.getY() - 1).setMaxY(this.getEyeY() + 3);
        }
        boolean flag = false;
        DamageSource damageSource = this.damageSources().mobAttack(this);

        for (LivingEntity living : this.level().getEntitiesOfClass(LivingEntity.class, aabb)) {
            if (living == this || this.isAlliedTo(living) || living.getType() == this.getType()) {
                continue;
            }
            // 距离检查（stretchY 模式下使用实体的 Y 坐标，否则使用中心点的 Y）
            double targetY = stretchY ? living.getY() : center.y;
            if (living.distanceToSqr(center.x, targetY, center.z) > radius * radius) {
                continue;
            }
            //百分比伤害默认0.05,封顶10
            float totalDamage = damageAmount;
            if (this.getIsPhase()) {
                float percent = living.getMaxHealth() * 0.05F;
                percent = Math.min(percent, damageAmount);
                totalDamage += percent;
            }
            // 造成伤害
            if (living.hurt(damageSource, totalDamage)) {
                flag = true;
                float prob = this.getIsPhase() ? 0.8F : 0.5F;
                if (this.random.nextFloat() < prob) {
                    MobEffectInstance existing = living.getEffect(ModEffects.EFFECTMOLECULAR_DESTRUCTION.get());
                    int level = 1;
                    if (existing != null) {
                        level += existing.getAmplifier();
                        living.removeEffectNoUpdate(ModEffects.EFFECTMOLECULAR_DESTRUCTION.get());
                    } else {
                        level--;
                    }
                    int amplifier = Mth.clamp(level, 0, 4);
                    living.addEffect(new MobEffectInstance(ModEffects.EFFECTMOLECULAR_DESTRUCTION.get(), 200, amplifier));
                }
                if (this.getIsPhase()) {
                    living.setSecondsOnFire(3);
                } else if (this.random.nextFloat() < 0.5F) {
                    living.setSecondsOnFire(3);
                }
                double dx = living.getX() - this.getX();
                double dz = living.getZ() - this.getZ();
                double distSq = Math.max(dx * dx + dz * dz, 0.001D);
                living.push(dx / distSq * knockbackAmount, 0.03D, dz / distSq * knockbackAmount);
                living.hasImpulse = true;
            }
        }
        return flag;
    }
    @Override
    public ItemEntity spawnAtLocation(ItemStack stack) {
        ItemEntity itementity = this.spawnAtLocation(stack, 0.0f);

        if (itementity != null) {
            itementity.setDeltaMovement(itementity.getDeltaMovement().multiply(0.0, 3.5, 0.0));
            itementity.setGlowingTag(true);
            itementity.setExtendedLifetime();
        }
        return itementity;
    }
    @Override
    public void positionRider(Entity passenger, MoveFunction callback) {
        if (this.getAttackState() != 10 && this.getAttackState() != 11 && this.getAttackState() != 12) {
            if (this.hasPassenger(passenger)) {
                passenger.stopRiding();
            }
            return;
        }
        super.positionRider(passenger, callback);
        if (this.hasPassenger(passenger) && this.getAttackState() >= 10 && this.attackTicks <= 60) {
            this.setYRot(this.yRotO);
            this.yBodyRot = this.yRotO;
            passenger.setDeltaMovement(0, passenger.getDeltaMovement().y, 0);
            Vec3[] waypoints = {
                    new Vec3(5, 1, -4.5),  // 点0 (attackTicks = 0)
                    new Vec3(5, 2, -3.5),  // 点1 (attackTicks = 6)
                    new Vec3(-3, 9.3, -2.3),  // 点2 (attackTicks = 22)
                    new Vec3(6.4, -1.4, -0.9),  // 点3 (attackTicks = 24)
                    new Vec3(6.4, -1.4, -0.9),  // 点4 (attackTicks = 27)
                    new Vec3(-2.8, 9.3, -4.1),  // 点5 (attackTicks = 36)
                    new Vec3(5.2, -1.6, -0.2),  // 点6 (attackTicks = 38)
                    new Vec3(5.2, -1.6, -0.2),  // 点7 (attackTicks = 41)
                    new Vec3(-3.8, 10.3, -2.6),  // 点8 (attackTicks = 54)
                    new Vec3(5, -2, 0),  // 点9 (attackTicks = 56)
                    new Vec3(5, -2, 0)   // 点10 (attackTicks = 60)
            };
            // 每段持续 tick 数 (共 10 段，总和 60)
            int[] segmentTicks = {6, 16, 2, 3, 9, 2, 3, 13, 2, 4};
            // 计算前缀和，得到每段的结束 tick
            int[] prefix = new int[segmentTicks.length + 1];
            for (int i = 0; i < segmentTicks.length; i++) {
                prefix[i + 1] = prefix[i] + segmentTicks[i];
            }
            int currentTick = this.attackTicks;
            int segment = 0;
            for (int i = 0; i < segmentTicks.length; i++) {
                if (currentTick <= prefix[i + 1]) {
                    segment = i;
                    break;
                }
            }
            // 计算段内插值进度 (0~1)
            double t = (double)(currentTick - prefix[segment]) / segmentTicks[segment];
            t = Mth.clamp(t, 0.0, 1.0);
            // 获取当前段的起点和终点
            Vec3 start = waypoints[segment];
            Vec3 end = waypoints[segment + 1];
            // 线性插值得到当前本地偏移
            double localForward = start.x + (end.x - start.x) * t;
            double localUp      = start.y + (end.y - start.y) * t;
            double localLeft    = start.z + (end.z - start.z) * t;
            //  转换到世界坐标
            float yawRad = (float) (this.getYRot() * Math.PI / 180F);
            double sin = Mth.sin(yawRad);
            double cos = Mth.cos(yawRad);
            // 前向量 (指向 Boss 面对的方向)
            double forwardX = -sin;
            double forwardZ =  cos;
            // 左向量 (指向 Boss 左侧)
            double leftX = -cos;
            double leftZ = -sin;
            double worldX = this.getX() + forwardX * localForward + leftX * localLeft;
            double worldZ = this.getZ() + forwardZ * localForward + leftZ * localLeft;
            double worldY = this.getY() + localUp;
            passenger.setPos(worldX, worldY, worldZ);
        }
        if (this.hasPassenger(passenger) && this.getAttackState() == 12 && this.attackTicks == 61) {
            passenger.setDeltaMovement(0, passenger.getDeltaMovement().y, 0);
            double yOffset = 1.5D;
            // 前方 4 格
            float distance = 4.0F;
            float angle = (float) (this.getYRot() * Math.PI / 180F);

            // 正前方坐标计算
            double x = this.getX() - Mth.sin(angle) * distance;
            double z = this.getZ() + Mth.cos(angle) * distance;
            double y = this.getY() + yOffset;

            passenger.setPos(x, y, z);
            passenger.stopRiding();
        }
    }

    private void BeatAttack(double inflateXZ, double inflateY, double range) {
        double yaw = (yBodyRot) * (Math.PI / 180);
        yaw += Math.PI / 2;
        double xExpand = range * Math.cos(yaw);
        double zExpand = range * Math.sin(yaw);
        AABB attackRange = this.getBoundingBox().inflate(inflateXZ, inflateY, inflateXZ).expandTowards(xExpand, 0, zExpand);

        if (!this.level().isClientSide()) {
            DamageSource damagesource = this.damageSources().mobAttack(this);
            for (LivingEntity entity : this.level().getEntitiesOfClass(LivingEntity.class, attackRange)) {
                if (!isAlliedTo(entity) && entity != this) {

                    boolean flag = entity.hurt(damagesource, 10F);


                    if (entity.isDamageSourceBlocked(damagesource) && entity instanceof Player player) {

                        YyyUtil.disableShield(player, 100);
                    }

                    if (flag) {
                        beat = true;
                        if (entity.isAlive()) {
                            if (entity.isShiftKeyDown()) {
                                entity.setShiftKeyDown(false);
                            }
                            if (this.getPassengers().isEmpty()) {
                                entity.startRiding(this, true);
                            }
                        }
                    }
                }
            }
        }
    }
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
    private void EarthQuake(double area) {
        if (!this.level().isClientSide) {
            DamageSource damagesource = this.damageSources().mobAttack(this);
            for (LivingEntity entity : this.level().getEntitiesOfClass(LivingEntity.class, this.getBoundingBox().inflate(area))) {
                if (!isAlliedTo(entity) && !(entity instanceof DreadStarEntity) && entity != this) {
                    boolean flag = entity.hurt(damagesource, (float) ((float) this.getAttributeValue(Attributes.ATTACK_DAMAGE) * (this.getIsPhase() ? 25 : 20)));
                    if (entity.isDamageSourceBlocked(damagesource) && entity instanceof Player player) {
                        YyyUtil.disableShield(player, 100);
                    }

                    if (flag) {
                        double d0 = entity.getX() - this.getX();
                        double d1 = entity.getZ() - this.getZ();
                        double d2 = Math.max(d0 * d0 + d1 * d1, 0.001D);
                        entity.push(d0 / d2 * 2D, 0.6D, d1 / d2 * 2D);
                    }
                }
            }
        }
    }
    private void jumpattack() {
        if (!this.level().isClientSide) {
            float yaw = this.getYRot();
            double rad = MathHelper.modelDegrees(yaw);      // 使用你的弧度转换方法
            double cx = this.getX() - Math.sin(rad) * 2.0;
            double cz = this.getZ() + Math.cos(rad) * 2.0;
            double radiusSq = 9.0;

            DamageSource damagesource = this.damageSources().mobAttack(this);
            float damage = (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE) * 22.0f;

            for (LivingEntity entity : this.level().getEntitiesOfClass(LivingEntity.class, this.getBoundingBox().inflate(7))) {
                if (!isAlliedTo(entity) && !(entity instanceof DreadStarEntity) && entity != this
                        && entity.distanceToSqr(cx, entity.getY(), cz) <= radiusSq) {
                    boolean flag = entity.hurt(damagesource, damage);
                    if (entity.isDamageSourceBlocked(damagesource) && entity instanceof Player player) {
                        YyyUtil.disableShield(player, 100);
                    }
                    if (flag) {
                        double dx = entity.getX() - this.getX();
                        double dz = entity.getZ() - this.getZ();
                        double dist = Math.sqrt(dx * dx + dz * dz);
                        if (dist > 0.001) {
                            entity.push(dx / dist * 0.5, 0.3, dz / dist * 0.5);
                        }
                        entity.addEffect(new MobEffectInstance(ModEffects.EFFECTMOLECULAR_DESTRUCTION.get(), 240, 3));
                    }
                }
            }
        }
    }
    private void Makeparticle(float vec, float math, int duration, int r, int g, int b, float alpha, float scale) {
        if (this.level().isClientSide) {
            float f = Mth.cos(this.yBodyRot * ((float) Math.PI / 180F));
            float f1 = Mth.sin(this.yBodyRot * ((float) Math.PI / 180F));
            double theta = (yBodyRot) * (Math.PI / 180);
            theta += Math.PI / 2;
            double vecX = Math.cos(theta);
            double vecZ = Math.sin(theta);
            this.level().addParticle(new RingParticleOptions(0f, (float) Math.PI / 2f, duration, r, g, b, alpha, scale, false, 0),
                    getX() + vec * vecX + f * math,
                    getY() + 0.2f,
                    getZ() + vec * vecZ + f1 * math,
                    0, 0, 0);
        }
    }
    private void Makeparticleconstant(float vec, float math, int duration, int r, int g, int b, float alpha, float scale) {
        if (this.level().isClientSide) {
            float f = Mth.cos(this.yBodyRot * ((float) Math.PI / 180F));
            float f1 = Mth.sin(this.yBodyRot * ((float) Math.PI / 180F));
            double theta = (yBodyRot) * (Math.PI / 180);
            theta += Math.PI / 2;
            double vecX = Math.cos(theta);
            double vecZ = Math.sin(theta);
            this.level().addParticle(new RingParticleOptions(0f, (float) Math.PI / 2f, duration, r, g, b, alpha, scale, false, 1),
                    getX() + vec * vecX + f * math,
                    getY() + 0.2f,
                    getZ() + vec * vecZ + f1 * math,
                    0, 0, 0);
        }
    }
    private void Makeparticleblock(float vec, float math) {
        if (this.level().isClientSide) {
            float f = Mth.cos(this.yBodyRot * ((float) Math.PI / 180F));
            float f1 = Mth.sin(this.yBodyRot * ((float) Math.PI / 180F));
            double theta = (yBodyRot) * (Math.PI / 180);
            theta += Math.PI / 2;
            double vecX = Math.cos(theta);
            double vecZ = Math.sin(theta);

            for (int i = 0; i < 80 + random.nextInt(12); i++) {
                double velX = getRandom().nextGaussian() * 0.07D;
                double velY = getRandom().nextGaussian() * 0.07D;
                double velZ = getRandom().nextGaussian() * 0.07D;
                float angle = (0.01745329251F * this.yBodyRot) + i;
                double extraX = 2F * Mth.sin((float) (Math.PI + angle));
                double extraY = 0.3F;
                double extraZ = 2F * Mth.cos(angle);
                double spawnX = getX() + vec * vecX + extraX + f * math;
                double spawnY = getY();
                double spawnZ = getZ() + vec * vecZ + extraZ + f1 * math;
                BlockPos hitPos = new BlockPos((int) spawnX, (int) spawnY, (int) spawnZ);
                BlockState block = level().getBlockState(hitPos.below());
                if (block.getRenderShape() != RenderShape.INVISIBLE) {
                    this.level().addParticle(
                            new BlockParticleOption(ParticleTypes.BLOCK, block),
                            spawnX, spawnY, spawnZ,
                            velX, velY, velZ
                    );
                }
            }
        }
    }
    private Vec3 createInitialBeamVec() {
        LivingEntity target = this.getTarget();
        if (target != null && target.isAlive()) {
            // 随机偏移：X: ±2, Z: +-3, 旋转角度 ±2°，目前把旋转角度，x偏移调成了0，
            Vec3 randomRot = new Vec3(-2 + random.nextFloat() * 4F, 0, -3 + 6 * random.nextFloat())
                    .yRot((float) Math.toRadians(-this.yBodyRot + 2 - random.nextFloat() * 4));
            return target.position().add(randomRot);
        } else {
            // 无目标时，前方6格，高度随机10或50
            Vec3 vec3 = new Vec3(0, random.nextBoolean() ? 50 : 10, 6).yRot((float) Math.toRadians(-this.yBodyRot));
            return this.getBeamShootFrom(1.0F).add(vec3);
        }
    }
    private void swingmove(int tick, int offset, float duration, boolean inversion, float speedModifier) {
        LivingEntity target = this.getTarget();
        if (target == null) return;
        double radians = Math.toRadians(this.getYRot() + 90F);
        Vec3 pounceVec = new Vec3(Math.cos(radians), 0.0, Math.sin(radians)).normalize();
        float tickFactor = MathHelper.getTickFactor(tick - offset, duration, inversion);
        float targetDistance = (float) this.distanceTo(target);
        float distFactor = MathHelper.getTickFactor(targetDistance, this.getBbWidth(), false);
        float exponent = 1.0F;                     // 与原版调用时传入的 1 相同
        float speedFactor = (float) Math.pow(tickFactor, exponent)
                * (float) Math.pow(2, -exponent * (1 - tickFactor))
                * distFactor;
        float speedMultiplier = speedModifier * speedFactor;
        double baseValue = this.getAttributeBaseValue(Attributes.MOVEMENT_SPEED) * 2F;
        double moveSpeed = Math.min(this.getAttributeValue(Attributes.MOVEMENT_SPEED), baseValue + baseValue * 0.4);
        this.setDeltaMovement(pounceVec.x * moveSpeed * speedMultiplier, this.getDeltaMovement().y, pounceVec.z * moveSpeed * speedMultiplier);
    }
    private void BlockBreaking(){
        AABB aabb = this.getBoundingBox().inflate(0.5D, 0.1D, 0.5D);
        for (BlockPos blockpos : BlockPos.betweenClosed(
                Mth.floor(aabb.minX), Mth.floor(this.getY()), Mth.floor(aabb.minZ),
                Mth.floor(aabb.maxX), Mth.floor(aabb.maxY), Mth.floor(aabb.maxZ))) {
            BlockState blockstate = this.level().getBlockState(blockpos);
            float hardness = blockstate.getDestroySpeed(this.level(), blockpos);
            if (!blockstate.isAir() && hardness > 0 && hardness <= 5
                    && blockstate.canEntityDestroy(this.level(), blockpos, this)
                    && net.minecraftforge.event.ForgeEventFactory.onEntityDestroyBlock(this, blockpos, blockstate)) {
                boolean drop = this.random.nextFloat() < 0.6F;
                this.level().destroyBlock(blockpos, drop, this);
            }
        }
    }
    private void launch(Entity entityHit) {
        double d0 = entityHit.getX() - this.getX();
        double d1 = entityHit.getZ() - this.getZ();
        double d2 = Math.max(d0 * d0 + d1 * d1, 0.02D);
        entityHit.push(d0 / d2 * 1.5D, 0.2D, d1 / d2 * 1.5D);
    }

    public void setIsAwaken(boolean isAwaken) {
        this.entityData.set(IS_AWAKEN, isAwaken);
        this.bossInfo.setVisible(getIsAwaken());
    }
    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor p_29678_, DifficultyInstance p_29679_, MobSpawnType spawnType, @Nullable SpawnGroupData p_29681_, @Nullable CompoundTag p_29682_) {
        SpawnGroupData spawngroupdata = super.finalizeSpawn(p_29678_, p_29679_, spawnType, p_29681_, p_29682_);

        if (spawnType == MobSpawnType.COMMAND
                || spawnType == MobSpawnType.SPAWN_EGG
                || spawnType == MobSpawnType.SPAWNER
                || spawnType == MobSpawnType.DISPENSER) {
            this.setIsAwaken(true);
        }
        return spawngroupdata;
    }
    public void setIsPhase(boolean isPhase) {
        this.entityData.set(IS_PHASE, isPhase);
    }
    public boolean getIsPhase() {
        return this.entityData.get(IS_PHASE);
    }
    public void setBeamEndPosition(@Nullable Vec3 vec3) {
        this.entityData.set(BEAM_END_POS, Optional.ofNullable(vec3));
    }

    @Nullable
    public Vec3 getBeamEndPosition() {
        return this.entityData.get(BEAM_END_POS).orElse(null);
    }
    public boolean isFiring() {
        return this.entityData.get(IS_FIRING);
    }

    public void setFiring(boolean firing) {
        this.entityData.set(IS_FIRING, firing);
    }
    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (this.getAttackState() == 12 && this.attackTicks <= 60 && !source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            return false;
        }
        if (this.getAttackState() == 50 && !source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            return false;
        }
        if (!level().isClientSide && source.getEntity() instanceof LivingEntity && amount > 5) {
            this.rage = Math.min(MAX_RAGE, this.rage + 1);
        }
        boolean success = super.hurt(source, amount);
        if (success && !getIsAwaken() && isAlive()) {
            setIsAwaken(true);
        }
        return success;
    }
    @Override
    public void startSeenByPlayer(ServerPlayer player) {
        super.startSeenByPlayer(player);
        this.bossInfo.addPlayer(player);
    }
    @Override
    public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        this.bossInfo.removePlayer(player);
    }
    public void setCustomName(@Nullable Component name) {
        super.setCustomName(name);
        this.bossInfo.setName(this.getDisplayName());
    }
    @Override
    protected void registerGoals() {
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
        this.goalSelector.addGoal(0, new AwakenGoal());
        this.goalSelector.addGoal(9, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(7, new RandomStrollGoal(this, 1.0D, 80));
        this.goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(5, new CustomAttackGoal(this, 0, 3, 0, 30, 15, 5.0F) {
            @Override
            public boolean canUse() {
                return super.canUse() && DreadStarEntity.this.getRandom().nextFloat() * 100.0F < 40f;
            }
            @Override
            public void start() {
                super.start();
                int rand = getRandom().nextInt(4);
                setAttackRandom(rand);
                String animName;
                switch (rand) {
                    case 0 -> animName = "rightattack";
                    case 1 -> animName = "leftattack";
                    case 2 -> animName = "rightattackweak";
                    default -> animName = "leftattackweak";
                }
                DreadStarEntity.this.rage = Math.min(MAX_RAGE, DreadStarEntity.this.rage + 1);
            }
            @Override
            public void stop() {
                super.stop();
            }
        });
        this.goalSelector.addGoal(4, new CustomAttackGoal(this, 0, 2, 0, 50, 12, 6.5F) {
            @Override
            public boolean canUse() {
                return super.canUse() && DreadStarEntity.this.getRandom().nextFloat() * 100.0F < 50f && DreadStarEntity.this.skill_cooldown <= 0;
            }
            @Override
            public void start() {
                super.start();
                DreadStarEntity.this.rage = Math.min(MAX_RAGE, DreadStarEntity.this.rage + 2);
            }
            @Override
            public void stop() {
                super.stop();
                DreadStarEntity.this.skill_cooldown = SKILL_COOLDOWN;
            }
        });
        this.goalSelector.addGoal(4, new CustomAttackGoal(this, 0, 4, 10, 20, 13, 6.0F) {
            @Override
            public boolean canUse() {
                return super.canUse()
                        && DreadStarEntity.this.getRandom().nextFloat() * 100.0F < 30f
                        && DreadStarEntity.this.beat_cooldown <= 0
                        && DreadStarEntity.this.getTarget() != null
                        && DreadStarEntity.this.getTarget().isAlive()
                        && !DreadStarEntity.this.getTarget().hasPassenger(DreadStarEntity.this);
            }
            @Override
            public void start() {
                super.start();
                DreadStarEntity.this.rage = Math.min(MAX_RAGE, DreadStarEntity.this.rage + 2);
            }
            @Override
            public void stop() {
                super.stop();
                DreadStarEntity.this.beat_cooldown = BEAT_COOLDOWN;
            }
        });
        this.goalSelector.addGoal(4, new HeadBeamCustomState(this, 0, 5, 0, 140, 18) {
            @Override
            public boolean canUse() {
                return super.canUse()
                        && DreadStarEntity.this.getRandom().nextFloat() * 100.0F < 100f
                        && DreadStarEntity.this.headbeam_cooldown <= 0
                        && DreadStarEntity.this.getTarget() != null
                        && DreadStarEntity.this.getTarget().isAlive()
                        && DreadStarEntity.this.distanceTo(DreadStarEntity.this.getTarget()) <= 40F
                        && DreadStarEntity.this.getSensing().hasLineOfSight(DreadStarEntity.this.getTarget())
                        && DreadStarEntity.this.rage == MAX_RAGE;
            }
            @Override
            public void start() {
                super.start();
            }
            @Override
            public void stop() {
                super.stop();
                DreadStarEntity.this.rage = 0;
                DreadStarEntity.this.headbeam_cooldown = HEADBEAM_COOLDOWN;
            }
        });
        this.goalSelector.addGoal(4, new CustomStateGoal(this, 0, 6, 0, 95, 20) {
            @Override
            public boolean canUse() {
                return super.canUse()
                        && DreadStarEntity.this.getRandom().nextFloat() * 100.0F < 25f
                        && DreadStarEntity.this.shoot_cooldown <= 0
                        && DreadStarEntity.this.getTarget() != null
                        && DreadStarEntity.this.getTarget().isAlive()
                        && entity.getSensing().hasLineOfSight(entity.getTarget())
                        && entity.distanceTo(entity.getTarget()) >= 6F
                        && entity.distanceTo(entity.getTarget()) <= 30F;
            }
            @Override
            public void start() {
                super.start();
                DreadStarEntity.this.rage = Math.min(MAX_RAGE, DreadStarEntity.this.rage + 2);
            }
            @Override
            public void tick() {
                LivingEntity target = entity.getTarget();
                if(target !=null){
                    boolean flag = entity.attackTicks < attackseetick;
                    if(flag){
                        entity.getLookControl().setLookAt(target,  40.0F, 30.0F);
                        entity.lookAt(target, 40.0F, 30.0F);
                    }else{
                        if(attackTicks >=20 && attackTicks <= 77) {

                        }
                    }

                }else{
                    entity.setYRot(entity.yRotO);
                }
            }
            @Override
            public boolean canContinueToUse() {
                LivingEntity target = entity.getTarget();
                if (target == null || !target.isAlive()) {
                    return false;
                }
                return super.canContinueToUse();
            }
            @Override
            public void stop() {
                super.stop();
                DreadStarEntity.this.shoot_cooldown = SHOOT_COOLDOWN;
            }
        });
        this.goalSelector.addGoal(0, new PhaseChangeGoal(this, 0, 50, 0, 55));
        this.goalSelector.addGoal(4, new Bombshoot(this, 0, 7, 0, 50, 10, 24));
        this.goalSelector.addGoal(3, new BeatSuccessGoal(this, 12, 12, 0, 76, 0));
        this.goalSelector.addGoal(3, new CustomStateGoal(this, 11, 11, 0, 17, 0) {
            @Override
            public void stop() {
                super.stop();
            }
        });
        this.goalSelector.addGoal(4, new DSBeatState(this,4,10,11,15,0));
        this.goalSelector.addGoal(4, new CustomAttackGoal(this, 0, 8, 0, 40, 3, 16.0F) {
            @Override
            public boolean canUse() {
                return super.canUse() && DreadStarEntity.this.getRandom().nextFloat() * 100.0F < 35f && DreadStarEntity.this.foot_cooldown <= 0 && DreadStarEntity.this.getIsPhase();
            }
            @Override
            public void start() {
                super.start();
                DreadStarEntity.this.rage = Math.min(MAX_RAGE, DreadStarEntity.this.rage + 2);
            }
            @Override
            public void stop() {
                super.stop();
                DreadStarEntity.this.foot_cooldown = FOOT_COOLDOWN;
            }
        });
        this.goalSelector.addGoal(4, new CustomAttackGoal(this, 0, 9, 0, 75, 15, 9.0F) {
            @Override
            public boolean canUse() {
                return super.canUse()
                        && DreadStarEntity.this.getRandom().nextFloat() * 100.0F < 40f
                        && DreadStarEntity.this.swing_cooldown <= 0
                        && this.entity.distanceTo(entity.getTarget()) >= 4F;
            }
            @Override
            public void start() {
                super.start();
                DreadStarEntity.this.rage = Math.min(MAX_RAGE, DreadStarEntity.this.rage + 2);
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
                        if (entity.attackTicks < 20) {
                            entity.getLookControl().setLookAt(target, 0F, 30.0F);
                            entity.setYRot(entity.yRotO);
                            DreadStarEntity.this.swingmove(attackTicks, 15, 5, true, 2.6F);
                        }
                        else if (entity.attackTicks >= 28 && entity.attackTicks <= 38) {
                            entity.getLookControl().setLookAt(target,  7.0F, 10.0F);
                            entity.lookAt(target, 7.0F, 10.0F);
                            DreadStarEntity.this.swingmove(attackTicks, 28, 10, false, 2.6F);
                        }
                        else if (entity.attackTicks > 38 && entity.attackTicks <= 55) {
                            entity.getLookControl().setLookAt(target, 0F, 30.0F);
                            entity.setYRot(entity.yRotO);
                            DreadStarEntity.this.swingmove(attackTicks, 39, 26, true, 3.2F);
                        }
                        else if (entity.attackTicks > 55) {
                            entity.getLookControl().setLookAt(target,  10.0F, 10.0F);
                            entity.lookAt(target, 10.0F, 10.0F);
                            DreadStarEntity.this.swingmove(attackTicks, 56, 4, true, 0.2F);
                        }
                    }

                }else{
                    entity.setYRot(entity.yRotO);
                }

                this.entity.getNavigation().stop();
            }
            @Override
            public void stop() {
                super.stop();
                DreadStarEntity.this.swing_cooldown = SWING_COOLDOWN;
            }
        });
        this.goalSelector.addGoal(4, new CustomAttackGoal(this, 0, 13, 0, 40, 15, 20.0F) {
            @Override
            public boolean canUse() {
                return super.canUse()
                        && DreadStarEntity.this.getRandom().nextFloat() * 100.0F < 35f
                        && DreadStarEntity.this.punch_cooldown <= 0
                        && entity.getSensing().hasLineOfSight(entity.getTarget())
                        && this.entity.distanceTo(entity.getTarget()) >= 5F;
            }
            @Override
            public void start() {
                super.start();
                DreadStarEntity.this.rage = Math.min(MAX_RAGE, DreadStarEntity.this.rage + 2);
            }
            @Override
            public void tick() {
                LivingEntity target = entity.getTarget();

                if(target !=null){
                    boolean flag = entity.attackTicks < attackseetick;
                    if(flag){
                        entity.getLookControl().setLookAt(target,  8.0F, 30.0F);
                        entity.lookAt(target, 8.0F, 30.0F);
                    }else{
                        if (entity.attackTicks > 15 && entity.attackTicks <= 19) {
                            if (net.minecraftforge.event.ForgeEventFactory.getMobGriefingEvent(entity.level(), entity)) {
                                BlockBreaking();
                            }
                            entity.getLookControl().setLookAt(target, 0F, 30.0F);
                            entity.setYRot(entity.yRotO);
                            DreadStarEntity.this.swingmove(attackTicks, 16, 5, true, 20.0F);
                        }
                    }

                }else{
                    entity.setYRot(entity.yRotO);
                }

                this.entity.getNavigation().stop();
            }
            @Override
            public void stop() {
                super.stop();
                DreadStarEntity.this.punch_cooldown = PUNCH_COOLDOWN;
            }
        });
        this.goalSelector.addGoal(4, new CustomAttackGoal(this, 0, 14, 0, 60, 9, 26.0F) {
            @Override
            public boolean canUse() {
                return super.canUse()
                        && DreadStarEntity.this.getRandom().nextFloat() * 100.0F < 35f
                        && DreadStarEntity.this.jump_cooldown <= 0
                        && this.entity.distanceTo(entity.getTarget()) >= 4F
                        && DreadStarEntity.this.getIsPhase();
            }
            @Override
            public void start() {
                super.start();
                DreadStarEntity.this.rage = Math.min(MAX_RAGE, DreadStarEntity.this.rage + 2);
            }
            @Override
            public void stop() {
                super.stop();
                DreadStarEntity.this.jump_cooldown = JUMP_COOLDOWN;
            }
        });
        this.goalSelector.addGoal(6, new CustomMoveGoal(this, false, 1.0D) {
            @Override
            public boolean canUse() {
                return super.canUse();
            }
        });
    }
    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(IS_AWAKEN, false);
        this.entityData.define(ATTACKRANDOM, 0);
        this.entityData.define(IS_FIRING, false);
        this.entityData.define(BEAM_END_POS, Optional.empty());
        this.entityData.define(IS_PHASE, false);
    }
    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putBoolean("is_awaken", getIsAwaken());
        compound.putFloat("deactivate_progress", this.deactivateProgress);
        compound.putFloat("prev_deactivate_progress", this.prevDeactivateProgress);
        compound.putInt("rage", this.rage);
        compound.putBoolean("is_Phase", getIsPhase());
    }
    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        setIsAwaken(compound.getBoolean("is_awaken"));
        setIsPhase(compound.getBoolean("is_Phase"));
        this.deactivateProgress = compound.getFloat("deactivate_progress");
        this.prevDeactivateProgress = compound.getFloat("prev_deactivate_progress");
        this.rage = compound.getInt("rage");
        if (this.hasCustomName()) {
            this.bossInfo.setName(this.getDisplayName());
        }
    }
    static class HeadBeamCustomState extends CustomStateGoal {
        private final DreadStarEntity entity;

        public HeadBeamCustomState(DreadStarEntity entity, int getAttackState, int attackstate, int attackendstate, int attackMaxtick, int attackseetick) {
            super(entity, getAttackState, attackstate, attackendstate, attackMaxtick, attackseetick);
            this.entity = entity;
        }

        @Override
        public void start() {
            super.start();
        }

        @Override
        public boolean canContinueToUse() {
            LivingEntity target = entity.getTarget();
            if (target == null || !target.isAlive()) {
                return false;
            }
            return super.canContinueToUse();
        }


        @Override
        public void tick() {
            LivingEntity target = entity.getTarget();
            if(target !=null){
                boolean flag = entity.attackTicks < attackseetick;
                if(flag){
                    entity.getLookControl().setLookAt(target,  40.0F, 40.0F);
                    entity.lookAt(target, 40.0F, 40.0F);
                }
            }
        }


        @Override
        public void stop() {
            super.stop();
            entity.setFiring(false);
            entity.beamServerTarget = null;
            entity.setBeamEndPosition(null);
        }
    }
    static class PhaseChangeGoal extends Goal {
        protected final DreadStarEntity entity;
        private final int getattackstate;
        private final int attackstate;
        private final int attackendstate;
        private final int attackMaxtick;

        public PhaseChangeGoal(DreadStarEntity entity, int getattackstate, int attackstate, int attackendstate, int attackMaxtick) {
            this.entity = entity;
            this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK, Flag.JUMP));
            this.getattackstate = getattackstate;
            this.attackstate = attackstate;
            this.attackendstate = attackendstate;
            this.attackMaxtick = attackMaxtick;
        }

        @Override
        public boolean canUse() {
            return !this.entity.getIsPhase() && this.entity.getAttackState() == getattackstate && this.entity.isPhase();
        }

        @Override
        public void start() {
            this.entity.setIsPhase(true);
            if(getattackstate != attackstate) {
                this.entity.setAttackState(attackstate);
            }
        }

        @Override
        public void stop() {
            this.entity.setAttackState(attackendstate);
        }

        @Override
        public boolean canContinueToUse() {
            return attackMaxtick > 0 ? this.entity.attackTicks <= attackMaxtick : canUse();
        }
    }
    static class DSBeatState extends CustomStateGoal {
        private final DreadStarEntity entity;

        public DSBeatState(DreadStarEntity entity, int getAttackState, int attackstate, int attackendstate, int attackMaxtick, int attackseetick) {
            super(entity, getAttackState, attackstate, attackendstate, attackMaxtick, attackseetick);
            this.entity = entity;
        }

        @Override
        public void start() {
            super.start();
        }

        @Override
        public boolean canContinueToUse() {
            return super.canContinueToUse() && !entity.beat;
        }


        @Override
        public void tick() {
            if(this.entity.onGround()){
                Vec3 vector3d = entity.getDeltaMovement();
                float f = entity.getYRot() * ((float)Math.PI / 180F);
                Vec3 vector3d1 = new Vec3(-Mth.sin(f), entity.getDeltaMovement().y, Mth.cos(f)).scale(0.8D).add(vector3d.scale(0.8D));
                entity.setDeltaMovement(vector3d1.x, entity.getDeltaMovement().y, vector3d1.z);
                this.entity.hasImpulse = true;
            }
        }


        @Override
        public void stop() {
            if (entity.beat) {
                entity.setAttackState(12);
                entity.beat = false;
            } else {
                super.stop();
            }
        }
    }
    static class Bombshoot extends CustomAttackGoal {
        private final DreadStarEntity entity;

        public Bombshoot(DreadStarEntity entity, int getAttackState, int attackstate,
                         int attackendstate, int attackMaxtick, int attackseetick,
                         float attackrange) {
            super(entity, getAttackState, attackstate, attackendstate, attackMaxtick, attackseetick, attackrange);
            this.entity = entity;
            this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK, Flag.JUMP));
        }

        @Override
        public boolean canUse() {
            LivingEntity target = entity.getTarget();
            return super.canUse() && target != null
                    && this.entity.distanceTo(target) >= 10F
                    && this.entity.distanceTo(target) <= 30F
                    && this.entity.bomb_cooldown <= 0
                    && this.entity.getRandom().nextFloat() * 100.0F < 30
                    && this.entity.getSensing().hasLineOfSight(target);
        }

        @Override
        public void start() {
            super.start();
            this.entity.rage = Math.min(MAX_RAGE, this.entity.rage + 2);
        }

        @Override
        public void stop() {
            super.stop();
            this.entity.bomb_cooldown = BOMB_COOLDOWN;
        }

        @Override
        public void tick() {
            LivingEntity target = entity.getTarget();
            super.tick();

            if (target != null) {
                if (this.entity.attackTicks == 20) {
                    CameraShake.cameraShake(this.entity.level(), this.entity.position(), 16.0F, 0.4F, 10, 15);
                    int bombCount = this.entity.getIsPhase() ? 9 : 7;
                    int scattering = this.entity.getIsPhase() ? 8 : 6;
                    for (int i = 0; i < bombCount; ++i) {
                        float f = Mth.cos(this.entity.yBodyRot * ((float) Math.PI / 180F));
                        float f1 = Mth.sin(this.entity.yBodyRot * ((float) Math.PI / 180F));
                        double pos = (this.entity.yBodyRot) * (Math.PI / 180);
                        pos += Math.PI / 2;
                        double vecX = Math.cos(pos);
                        double vecZ = Math.sin(pos);
                        double vec = 2.53;
                        double math = 3.58D;
                        DreadstarBombEntity bomb = new DreadstarBombEntity(ModEntities.DREADSTAR_BOMB.get(), this.entity.level(), this.entity);
                        bomb.setPosRaw(this.entity.getX() + vec * vecX + f * math,
                                this.entity.getY(1.05),
                                this.entity.getZ() + vec * vecZ + f1 * math);

                        double d0 = target.getX() - bomb.getX();
                        double d1 = target.getBoundingBox().minY + target.getBbHeight() / 3.0F - bomb.getY();
                        double d2 = target.getZ() - bomb.getZ();
                        double d3 = Mth.sqrt((float) (d0 * d0 + d2 * d2));
                        bomb.shoot(d0, d1 + d3 * 0.95D, d2, 1.1F, 1 + i * scattering);
                        this.entity.level().addFreshEntity(bomb);
                    }
                }
            }
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }
    }
    class AwakenGoal extends Goal {

        public AwakenGoal() {
            this.setFlags(EnumSet.of(Flag.JUMP, Flag.LOOK, Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            return deactivateProgress > 0F;
        }

        public boolean requiresUpdateEveryTick() {
            return true;
        }

        @Override
        public void tick() {
            DreadStarEntity.this.setDeltaMovement(0, DreadStarEntity.this.getDeltaMovement().y, 0);
        }
    }
    public class BeatSuccessGoal extends Goal {
        protected final BossMonster entity;
        private final int getattackstate;
        private final int attackstate;
        protected final int attackendstate;
        private final int attackfinaltick;
        protected final int attackseetick;

        public BeatSuccessGoal(BossMonster entity, int getattackstate, int attackstate, int attackendstate, int attackfinaltick, int attackseetick) {
            this.entity = entity;
            this.setFlags(EnumSet.of(Flag.MOVE,Flag.LOOK,Flag.JUMP));
            this.getattackstate = getattackstate;
            this.attackstate = attackstate;
            this.attackendstate = attackendstate;
            this.attackfinaltick = attackfinaltick;
            this.attackseetick = attackseetick;
        }


        @Override
        public boolean canUse() {
            return this.entity.getAttackState() == getattackstate;
        }

        @Override
        public void start() {
            if(getattackstate != attackstate) {
                this.entity.setAttackState(attackstate);
            }
        }
        @Override
        public boolean isInterruptable() {
            return false;
        }
        @Override
        public void stop() {
            this.entity.setAttackState(attackendstate);
        }

        @Override
        public boolean canContinueToUse() {
            LivingEntity target = entity.getTarget();
            if (target == null || !target.isAlive()) {
                return false;
            }
            return attackfinaltick > 0 ? this.entity.attackTicks <= attackfinaltick && this.entity.getAttackState() == attackstate : canUse();
        }


        public void tick() {

        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }

    }
}
