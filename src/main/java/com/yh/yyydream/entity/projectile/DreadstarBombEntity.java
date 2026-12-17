package com.yh.yyydream.entity.projectile;

import com.yh.yyydream.client.particle.CircleExplodeParticleOption;
import com.yh.yyydream.entity.Bosses.DreadStarEntity;
import com.yh.yyydream.init.ModEffects;
import com.yh.yyydream.init.ModParticle;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.fluids.FluidType;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;


public class DreadstarBombEntity extends ThrowableProjectile implements GeoEntity {
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }
    private Vec3[] trailPositions = new Vec3[64];   // 存储最近64个位置
    private int trailPointer = -1;
    public boolean hasTrail() {
        return trailPointer != -1;
    }
    public static final RawAnimation ANIMATION = RawAnimation.begin().thenLoop("animation");
    public void registerControllers(AnimatableManager.ControllerRegistrar controllerRegistrar) {
        controllerRegistrar.add(new AnimationController<>(this, "normal", 0, state -> {
            state.setAnimation(ANIMATION);
            return PlayState.CONTINUE;
        }));
    }
    public DreadstarBombEntity(EntityType<DreadstarBombEntity> type, Level world) {
        super(type, world);
    }
    public DreadstarBombEntity(EntityType<DreadstarBombEntity> type, Level world, LivingEntity thrower) {
        super(type, thrower, world);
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
    @Override
    public boolean isPushable() {
        return false;
    }
    public float getLightLevelDependentMagicValue() {
        return 1.0F;
    }
    @Override
    protected float getGravity() {
        return 0.09F;
    }
    protected void onHit(HitResult p_37628_) {
        super.onHit(p_37628_);
        if (p_37628_.getType() == HitResult.Type.BLOCK) {
            if (!this.level().isClientSide) {
                Shockwave();
                if (this.level() instanceof ServerLevel serverLevel) {
                    CircleExplodeParticleOption option = new CircleExplodeParticleOption(0.7765F, 0.0824F, 0.8588F, 2.5F, 2);
                    serverLevel.sendParticles(option, this.getX(), this.getY(), this.getZ(), 1, 0, 0, 0, 0);
                    serverLevel.sendParticles(ModParticle.DREADSTAR_BOMB_EXPLODE.get(), this.getX(), this.getY(),this.getZ(), 1, 0, 0, 0, 0);
                }
            }
            discard();
        }
    }
    private void Shockwave() {
        if (!this.level().isClientSide) {
            double radius = 3.3D;
            float damage = 8.0F;
            if (this.getOwner() instanceof LivingEntity) {
                LivingEntity shooter = (LivingEntity)this.getOwner();
                DamageSource damagesource = shooter != null ? this.damageSources().mobProjectile(this, shooter) : this.damageSources().magic();
                for (LivingEntity entity : this.level().getEntitiesOfClass(LivingEntity.class, this.getBoundingBox().inflate(radius))) {
                    if (!isAlliedTo(entity) && !(entity instanceof DreadStarEntity)) {
                        boolean flag = entity.hurt(damagesource, damage);
                        if (flag) {
                            double d0 = entity.getX() - this.getX();
                            double d1 = entity.getZ() - this.getZ();
                            double d2 = Math.max(d0 * d0 + d1 * d1, 0.001D);
                            entity.push(d0 / d2 * 0.15D, 0.15D, d1 / d2 * 0.1D);
                            entity.addEffect(new MobEffectInstance(ModEffects.EFFECTMOLECULAR_DESTRUCTION.get(), 160, 0));
                        }
                    }
                }
            }
        }
    }
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
        Entity shooter = this.getOwner();
        if (!this.level().isClientSide &&
                !(result.getEntity() instanceof DreadstarBombEntity ||
                        shooter instanceof DreadStarEntity &&
                                (result.getEntity() instanceof DreadStarEntity))) {
            Entity entity = result.getEntity();
            Entity entity1 = this.getOwner();
            boolean flag;
            if (entity1 instanceof LivingEntity) {
                LivingEntity livingentity = (LivingEntity) entity1;
                flag = entity.hurt(this.damageSources().mobProjectile(this, livingentity), 8);
                if (flag) {
                    if (entity.isAlive()) {
                        livingentity.addEffect(new MobEffectInstance(ModEffects.EFFECTMOLECULAR_DESTRUCTION.get(), 200, 1));
                    }
                }
            } else {
                entity.hurt(this.damageSources().magic(), 8);
            }
        }
    }
    @Override
    public void tick() {
        super.tick();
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
        if(tickCount > 140) {
            this.discard();
        }
    }
}
