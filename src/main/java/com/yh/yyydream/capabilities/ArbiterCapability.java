package com.yh.yyydream.capabilities;

import com.yh.yyydream.Yyydream;
import com.yh.yyydream.entity.projectile.DreadstarMeteorEntity;
import com.yh.yyydream.init.ModEntities;
import com.yh.yyydream.init.ModParticle;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraftforge.common.util.LazyOptional;

import javax.annotation.Nonnull;
import java.util.List;

public class ArbiterCapability {
    public static ResourceLocation ID = new ResourceLocation(Yyydream.MODID, "arbiter_cap");


    public interface IArbiterCapability extends INBTSerializable<CompoundTag> {
        void tick(LivingEntity entity);
        void setRush(boolean getCharge);
        void setTimer(int timer);
        void setChg(int chg);
        int getTimer();
        boolean isRush();
        int getChg();
    }

    public static class ArbiterCapabilityImp implements IArbiterCapability {

        private boolean rush;
        public int Timer;
        public int chg;
        public float damage;
        private boolean hasLanded;
        private int invulnerableTicks = 0;


        @Override
        public void tick(LivingEntity entity) {
            if (invulnerableTicks > 0) {
                invulnerableTicks--;
            }
            if (invulnerableTicks <= 0) {
                entity.setInvulnerable(false);
            }
            int currentTimer = getTimer();
            if (currentTimer <= 0) {
                setRush(false);
                hasLanded = false;
                return;
            }
            if (!isRush()) return;
            if (currentTimer <= 55 && entity.onGround() && !hasLanded) {
                entity.setInvulnerable(true);
                invulnerableTicks = 5;
                float progress = (float)(chg - 40) / (80 - 40); // 0.0 ~ 1.0
                float damageMultiplier = 0.7F + progress * 0.7F;   // 0.7 ~ 1.4
                explosion(entity, 13.0F * damageMultiplier, 2.0F + progress * 2.0F);
                hasLanded = true;
                setRush(false);
                setTimer(0);
                return;
            }
            setTimer(currentTimer - 1);
        }
        private void explosion(LivingEntity entity, float dmg, float radius) {
            if (entity == null) return;
            if (entity.level() instanceof ServerLevel serverLevel) {
                serverLevel.sendParticles(
                        ModParticle.DREADSTAR_JUMP_HIT.get(),
                        entity.getX(),
                        entity.getY(),
                        entity.getZ(),
                        1,
                        0, 0, 0,
                        0
                );
            }
            for (int i = 0; i < 8; ++i) {
                DreadstarMeteorEntity bomb = new DreadstarMeteorEntity(ModEntities.DREADSTAR_METEOR.get(), entity.level(), entity);
                bomb.setPosRaw(entity.getX(),
                        entity.getY(),
                        entity.getZ());
                float angle = entity.yHeadRot + (i * 45);
                double rad = Math.toRadians(angle);
                double vx = Math.cos(rad);
                double vz = Math.sin(rad);
                float progress = (float)(chg - 40) / (80 - 40);
                float speed = 0.76F + progress * 0.24F;
                float vertical =0.57F +progress * 0.18F;
                bomb.shoot(vx,  vertical, vz, speed, 0);
                entity.level().addFreshEntity(bomb);
            }
            AABB aabb = entity.getBoundingBox().inflate(radius);
            List<LivingEntity> targets = entity.level().getEntitiesOfClass(LivingEntity.class, aabb);

            for (LivingEntity target : targets) {
                if (target == entity || target.isAlliedTo(entity) || !target.isAlive()) continue;
                target.hurt(entity.damageSources().mobAttack(entity), dmg);
            }
        }
        @Override
        public void setRush(boolean charge) {
            this.rush = charge;
        }

        @Override
        public boolean isRush() {
            return this.rush;
        }
        @Override
        public void setTimer(int timer) {
            this.Timer = timer;
        }
        @Override
        public void setChg(int chg) {
            this.chg = chg;
        }
        @Override
        public int getChg() {
            return chg;
        }
        @Override
        public int getTimer() {
            return Timer;
        }

        @Override
        public CompoundTag serializeNBT() {
            CompoundTag tag = new CompoundTag();
            tag.putBoolean("isRush", this.isRush());
            tag.putInt("timer", this.getTimer());
            tag.putInt("chg", this.getChg());
            return tag;
        }

        @Override
        public void deserializeNBT(CompoundTag nbt) {
            this.setRush(nbt.getBoolean("isRush"));
            this.setTimer(nbt.getInt("timer"));
            this.setChg(nbt.getInt("chg"));
        }
    }
    public static class ArbiterProvider implements ICapabilityProvider, ICapabilitySerializable<CompoundTag> {
        private final LazyOptional<IArbiterCapability> instance = LazyOptional.of(ArbiterCapabilityImp::new);
        @Override
        public CompoundTag serializeNBT() {
            return instance.orElseThrow(NullPointerException::new).serializeNBT();
        }
        @Override
        public void deserializeNBT(CompoundTag nbt) {
            instance.orElseThrow(NullPointerException::new).deserializeNBT(nbt);
        }
        @Nonnull
        @Override
        public <T> LazyOptional<T> getCapability(@Nonnull Capability<T> cap, Direction side) {
            return CapabilityHandler.ARBITER_CAPABILITY.orEmpty(cap, instance.cast());
        }
    }
}