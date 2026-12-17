package com.yh.yyydream.entity.projectile;

import com.yh.yyydream.entity.Bosses.DreadStarEntity;
import com.yh.yyydream.init.ModParticle;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.fluids.FluidType;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.List;

public class DreadstarBulletEntity extends Projectile implements GeoEntity {
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final float damage;
    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }
    private Vec3[] trailPositions = new Vec3[64];   // 存储最近64个位置
    private int trailPointer = -1;
    public boolean hasTrail() {
        return trailPointer != -1;
    }
    public static final RawAnimation NEW = RawAnimation.begin().thenLoop("new");
    public void registerControllers(AnimatableManager.ControllerRegistrar controllerRegistrar) {
        controllerRegistrar.add(new AnimationController<>(this, "normal", 0, state -> {
            state.setAnimation(NEW);
            return PlayState.CONTINUE;
        }));
    }
    public DreadstarBulletEntity(EntityType<? extends Projectile> entityType, Level level, float damage) {
        super(entityType, level);
        this.damage = damage;
    }
    public DreadstarBulletEntity(EntityType<? extends Projectile> entityType, Level level) {
        super(entityType, level);
        this.damage = 10;
    }
    @Override
    protected void defineSynchedData() {

    }
    @Override
    protected void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        return false;
    }
    public boolean isPushedByFluid(FluidType type) {
        return false;
    }
    @Override
    public boolean isPickable() {
        return false;
    }
    public Vec3 getTrailPosition(int pointer, float partialTick) {
        if (this.isRemoved()) {
            partialTick = 1.0F;
        }
        int i = this.trailPointer - pointer & 63;
        int j = this.trailPointer - pointer - 1 & 63;
        Vec3 d0 = this.trailPositions[j];
        Vec3 d1 = this.trailPositions[i].subtract(d0);
        return d0.add(d1.scale(partialTick));
    }
    @Override
    public boolean isPushable() {
        return false;
    }
    @Override
    public void tick() {
        super.tick();
        if(!level().isClientSide) {
            if (this.getOwner() instanceof LivingEntity) {
                LivingEntity owner = (LivingEntity) this.getOwner();
                Vec3 center = new Vec3(this.getX(), this.getY() + this.getBbHeight() / 2, this.getZ());
                double halfX = 0.7;
                double halfY = 0.7;
                double halfZ = 1.1;
                AABB rangeBox = new AABB(
                        center.x - halfX, center.y - halfY, center.z - halfZ,
                        center.x + halfX, center.y + halfY, center.z + halfZ
                );
                List<LivingEntity> targets = this.level().getEntitiesOfClass(LivingEntity.class, rangeBox, e -> e.isAlive() && !e.isAlliedTo(this) && e != owner);
                for (LivingEntity target : targets) {
                    boolean flag = target.hurt(this.damageSources().mobAttack(owner), this.damage);
                    if (flag) {
                        if (target.onGround()) {
                            Vec3 look = this.getLookAngle();
                            double horizLen = Math.sqrt(look.x * look.x + look.z * look.z);
                            Vec3 backward;
                            if (horizLen < 0.001) {
                                backward = new Vec3(0, 0, 0.2);
                            } else {
                                backward = new Vec3(-look.x / horizLen, 0, look.z / horizLen);
                            }
                            Vec3 knockback = backward.scale(0.18).add(0, 0.2, 0);
                            target.setDeltaMovement(knockback);
                        }
                        if (this.level() instanceof ServerLevel serverLevel) {
                            serverLevel.sendParticles(
                                    ModParticle.DREADSTAR_BULLET_HIT.get(),
                                    this.getX(),
                                    this.getY(),
                                    this.getZ(),
                                    1,
                                    0, 0, 0,
                                    0
                            );
                        }
                    }
                    this.discard();
                    break;
                }
            }
            if (this.horizontalCollision || this.verticalCollision) {
                this.discard();
                return;
            }
        }
        double gravity = 0.025;
        Vec3 motion = this.getDeltaMovement();
        this.setDeltaMovement(motion.x, motion.y - gravity, motion.z);
        this.move(MoverType.SELF, this.getDeltaMovement());
        Vec3 trailAt = this.position().add(0, this.getBbHeight() / 2F, 0);
        if (trailPointer == -1) {
            for (int i = 0; i < trailPositions.length; i++) {
                    trailPositions[i] = trailAt;
            }
        }
        if (++this.trailPointer == this.trailPositions.length) {
            this.trailPointer = 0;
        }
        this.trailPositions[this.trailPointer] = trailAt;
        if (this.tickCount >= 120) {
            this.discard();
        }
    }
}
