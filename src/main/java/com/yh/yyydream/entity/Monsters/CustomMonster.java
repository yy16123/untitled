package com.yh.yyydream.entity.Monsters;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.List;

public class CustomMonster extends ModMonster implements GeoEntity {//convert to monster not modmonster later
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    public CustomMonster(EntityType entity, Level world) {
        super(entity, world);
    }
    public static final EntityDataAccessor<Integer> ATTACK_STATE = SynchedEntityData.defineId(CustomMonster.class, EntityDataSerializers.INT);
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(ATTACK_STATE, 0);
    }
    public float DamageCap() {
        return Float.MAX_VALUE;
    }
    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (!level().isClientSide) {
            lastHurtTime = tickCount;
        }
        if (source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            return super.hurt(source, amount);
        }
        amount = Math.min(DamageCap(), amount);
        return super.hurt(source, amount);
    }

    public int deathtimer(){
        return 0;
    }

    public int customDeathTime = 0;

    public int attackTicks;

    private int lastHurtTime = -200;

    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
    }

    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);

    }
    public int getAttackState() {
        return this.entityData.get(ATTACK_STATE);
    }

    public void setAttackState(int input) {
        this.attackTicks = 0;
        this.entityData.set(ATTACK_STATE, input);
        this.level().broadcastEntityEvent(this, (byte) -input);
    }
    @Override
    public void handleEntityEvent(byte id) {
        if (id <= 0) {
            this.attackTicks = 0;
        }else {
            super.handleEntityEvent(id);
        }
    }
    public List<LivingEntity> getEntityLivingBaseNearby(double distanceX, double distanceY, double distanceZ, double radius) {
        return getEntitiesNearby(LivingEntity.class, distanceX, distanceY, distanceZ, radius);
    }
    public <T extends Entity> List<T> getEntitiesNearby(Class<T> entityClass, double dX, double dY, double dZ, double r) {
        return level().getEntitiesOfClass(entityClass, getBoundingBox().inflate(dX, dY, dZ), e -> e != this && distanceTo(e) <= r + e.getBbWidth() / 2f && e.getY() <= getY() + dY);
    }
    @Override
    public void tick() {
        super.tick();
        if (this.getAttackState() > 0) {
            ++this.attackTicks;
        }
        if (!level().isClientSide) {
            LivingEntity target = getTarget();
            if (target == null && tickCount - lastHurtTime >= 200) {
                if (tickCount % 20 == 0) {
                    float regen = getNatureRegen();
                    if (regen > 0) {
                        heal(regen);
                    }
                }
            }
        }
    }
    protected float getNatureRegen() {
        return 0.0F;
    }
    public boolean removeWhenFarAway(double p_21542_) {
        return true;
    }

    protected boolean shouldDespawnInPeaceful() {
        return true;
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllerRegistrar) {

    }
    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }
}