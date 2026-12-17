package com.yh.yyydream.entity.projectile;

import com.yh.yyydream.init.ModEffects;
import com.yh.yyydream.util.YyyDamageTypes;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.NetworkHooks;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SanctionEnergyBeamEntity extends Entity {
    public static final double RADIUS = 30;
    public LivingEntity caster;
    public double endPosX, endPosY, endPosZ;
    public double collidePosX, collidePosY, collidePosZ;
    public double prevCollidePosX, prevCollidePosY, prevCollidePosZ;
    public float renderYaw, renderPitch;
    public float timer = 0f;
    public boolean on = true;
    public Direction blockSide = null;
    private static final EntityDataAccessor<Float> YAW = SynchedEntityData.defineId(SanctionEnergyBeamEntity.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> PITCH = SynchedEntityData.defineId(SanctionEnergyBeamEntity.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Integer> DURATION = SynchedEntityData.defineId(SanctionEnergyBeamEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> CASTER = SynchedEntityData.defineId(SanctionEnergyBeamEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> HEAD = SynchedEntityData.defineId(SanctionEnergyBeamEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> FIRE = SynchedEntityData.defineId(SanctionEnergyBeamEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Float> DAMAGE = SynchedEntityData.defineId(SanctionEnergyBeamEntity.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> HPDAMAGE = SynchedEntityData.defineId(SanctionEnergyBeamEntity.class, EntityDataSerializers.FLOAT);
    public float prevYaw;
    public float prevPitch;
    public SanctionEnergyBeamEntity(EntityType<? extends SanctionEnergyBeamEntity> type, Level world) {
        super(type, world);
        noCulling = true;
    }
    public SanctionEnergyBeamEntity(EntityType<? extends SanctionEnergyBeamEntity> type, Level world, LivingEntity caster, double x, double y, double z, float yaw, float pitch, int duration, float damage, float Hpdamage) {
        this(type, world);
        this.caster = caster;
        this.setYaw(yaw);
        this.setPitch(pitch);
        this.setDuration(duration);
        this.setPos(x, y, z);
        this.setDamage(damage);
        this.setHpDamage(Hpdamage);
        this.calculateEndPos();
        if (!world.isClientSide) {
            this.setCasterID(caster.getId());
        }
    }
    @Override
    public PushReaction getPistonPushReaction() {
        return PushReaction.IGNORE;
    }
    protected void updateWithCaster() {
        if (caster != null) {
            float yawRad = (float) Math.toRadians(caster.yHeadRot);
            float forwardX = - (float) Math.sin(yawRad);
            float forwardZ = (float) Math.cos(yawRad);
            float rightX = (float) Math.cos(yawRad);
            float rightZ = (float) Math.sin(yawRad);
            float rightOffset = -0.2f;
            float forwardOffset = 0.25f;
            double spawnX = caster.getX() + rightX * rightOffset + forwardX * forwardOffset;
            double spawnZ = caster.getZ() + rightZ * rightOffset + forwardZ * forwardOffset;
            double spawnY = caster.getY(0D) +1.35;
            this.setYaw((float) ((caster.yHeadRot + 90) * Math.PI / 180.0d));
            this.setPitch((float) (-caster.getXRot() * Math.PI / 180.0d));
            this.setPos(spawnX, spawnY, spawnZ);
        }
    }
    @Override
    public void tick() {
        super.tick();
        if (on) {
            if (timer < 3) timer += 1f;
        } else {
            if (timer > 0) timer -= 1f;
        }
        if (this.tickCount + 3 > getDuration()) {
            on = false;
        }
        if (this.tickCount >= getDuration()) {
            discard();
        }
        if (caster != null) {
            updateWithCaster();
            calculateEndPos();
        }
        prevCollidePosX = collidePosX;
        prevCollidePosY = collidePosY;
        prevCollidePosZ = collidePosZ;
        prevYaw = renderYaw;
        prevPitch = renderPitch;
        xo = getX();
        yo = getY();
        zo = getZ();
        if (tickCount == 1 && level().isClientSide) {
            caster = (LivingEntity) level().getEntity(getCasterID());
        }
        if (caster != null) {
            renderYaw = (float) ((caster.yHeadRot + 90.0d) * Math.PI / 180.0d);
            renderPitch = (float) (-caster.getXRot() * Math.PI / 180.0d);
        }
        if (caster != null && !caster.isAlive()) discard();
        this.calculateEndPos();
        Attacking();
    }
    private void Attacking() {
        List<LivingEntity> hit = raytraceEntities(level(), new Vec3(getX(), getY(), getZ()), new Vec3(endPosX, endPosY, endPosZ), false, true, true).entities;
        if (!level().isClientSide) {
            for (LivingEntity target : hit) {
                if (caster != null) {
                    if (!this.caster.isAlliedTo(target) && target != caster && tickCount % 2 == 0) {
                        boolean flag = target.hurt(YyyDamageTypes.EnergyBeamDamage(this, caster), (float) (this.getDamage() + target.getMaxHealth() * this.getHpDamage()));

                        if (flag) {
                            if (level().getRandom().nextFloat() < 0.8f) {
                                target.setSecondsOnFire(5);
                            }
                            if (level().getRandom().nextFloat() < 0.5f) {
                                MobEffectInstance existing = target.getEffect(ModEffects.EFFECTMOLECULAR_DESTRUCTION.get());
                                int level = 1;
                                if (existing != null) {
                                    level += existing.getAmplifier();
                                    target.removeEffectNoUpdate(ModEffects.EFFECTMOLECULAR_DESTRUCTION.get());
                                } else {
                                    level--;
                                }
                                int amplifier = Mth.clamp(level, 0, 4);
                                target.addEffect(new MobEffectInstance(ModEffects.EFFECTMOLECULAR_DESTRUCTION.get(), 300, amplifier));
                            }
                            target.invulnerableTime = 0;
                        }
                    }
                }
            }
        }
    }

    @Override
    protected void defineSynchedData() {
        this.entityData.define(YAW, 0F);
        this.entityData.define(PITCH, 0F);
        this.entityData.define(DURATION, 0);
        this.entityData.define(CASTER, -1);
        this.entityData.define(HEAD, 0);
        this.entityData.define(FIRE, false);
        this.entityData.define(DAMAGE, 0F);
        this.entityData.define(HPDAMAGE, 0F);
    }
    public float getDamage() {
        return entityData.get(DAMAGE);
    }
    public void setDamage(float damage) {
        entityData.set(DAMAGE, damage);
    }
    public float getHpDamage() {
        return entityData.get(HPDAMAGE);
    }
    public void setHpDamage(float damage) {
        entityData.set(HPDAMAGE, damage);
    }
    public float getYaw() {
        return entityData.get(YAW);
    }
    public void setYaw(float yaw) {
        entityData.set(YAW, yaw);
    }
    public float getPitch() {
        return entityData.get(PITCH);
    }
    public void setPitch(float pitch) {
        entityData.set(PITCH, pitch);
    }
    public int getDuration() {
        return entityData.get(DURATION);
    }
    public void setDuration(int duration) {
        entityData.set(DURATION, duration);
    }
    public int getHead() {
        return entityData.get(HEAD);
    }
    public void setHead(int head) {
        entityData.set(HEAD, head);
    }
    public int getCasterID() {
        return entityData.get(CASTER);
    }
    public void setCasterID(int id) {
        entityData.set(CASTER, id);
    }
    public boolean getFire() {
        return this.entityData.get(FIRE);
    }
    public void setFire(boolean fire) {
        this.entityData.set(FIRE, fire);
    }
    @Override
    protected void readAdditionalSaveData(CompoundTag nbt) {}
    @Override
    protected void addAdditionalSaveData(CompoundTag nbt) {}
    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket() {
        return NetworkHooks.getEntitySpawningPacket(this);
    }
    protected void calculateEndPos() {
        if (level().isClientSide()) {
            endPosX = getX() + RADIUS * Math.cos(renderYaw) * Math.cos(renderPitch);
            endPosZ = getZ() + RADIUS * Math.sin(renderYaw) * Math.cos(renderPitch);
            endPosY = getY() + RADIUS * Math.sin(renderPitch);
        } else {
            endPosX = getX() + RADIUS * Math.cos(getYaw()) * Math.cos(getPitch());
            endPosZ = getZ() + RADIUS * Math.sin(getYaw()) * Math.cos(getPitch());
            endPosY = getY() + RADIUS * Math.sin(getPitch());
        }
    }
    public LaserbeamHitResult raytraceEntities(Level world, Vec3 from, Vec3 to, boolean stopOnLiquid, boolean ignoreBlockWithoutBoundingBox, boolean returnLastUncollidableBlock) {
        LaserbeamHitResult result = new LaserbeamHitResult();
        result.setBlockHit(world.clip(new ClipContext(from, to, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this)));
        if (result.blockHit != null) {
            Vec3 hitVec = result.blockHit.getLocation();
            collidePosX = hitVec.x;
            collidePosY = hitVec.y;
            collidePosZ = hitVec.z;
            blockSide = result.blockHit.getDirection();
        } else {
            collidePosX = endPosX;
            collidePosY = endPosY;
            collidePosZ = endPosZ;
            blockSide = null;
        }
        List<LivingEntity> entities = world.getEntitiesOfClass(LivingEntity.class, new AABB(Math.min(getX(), collidePosX), Math.min(getY(), collidePosY), Math.min(getZ(), collidePosZ), Math.max(getX(), collidePosX), Math.max(getY(), collidePosY), Math.max(getZ(), collidePosZ)).inflate(1, 1, 1));
        for (LivingEntity entity : entities) {
            if (entity == caster) {
                continue;
            }
            float pad = entity.getPickRadius() + 0.5f;
            AABB aabb = entity.getBoundingBox().inflate(pad, pad, pad);
            Optional<Vec3> hit = aabb.clip(from, to);
            if (aabb.contains(from)) {
                result.addEntityHit(entity);
            } else if (hit.isPresent()) {
                result.addEntityHit(entity);
            }
        }
        return result;
    }
    @Override
    public void push(Entity entityIn) {
    }
    @Override
    public boolean canBeCollidedWith() {
        return false;
    }
    @Override
    public boolean isPushable() {
        return false;
    }
    @Override
    public boolean shouldRenderAtSqrDistance(double distance) {
        return distance < 1024;
    }
    public static class LaserbeamHitResult {
        protected BlockHitResult blockHit;
        protected final List<LivingEntity> entities = new ArrayList<>();
        public BlockHitResult getBlockHit() {
            return blockHit;
        }
        public void setBlockHit(HitResult rayTraceResult) {
            if (rayTraceResult.getType() == HitResult.Type.BLOCK)
                this.blockHit = (BlockHitResult) rayTraceResult;
        }
        public void addEntityHit(LivingEntity entity) {
            entities.add(entity);
        }
    }
}