//暂时废弃代码
//package com.yh.yyydream.entity.projectile;
//import com.yh.yyydream.init.ModEffects;
//import com.yh.yyydream.util.YyyDamageTypes;
//import net.minecraft.util.Mth;
//import net.minecraft.world.effect.MobEffectInstance;
//import net.minecraft.world.entity.EntityType;
//import net.minecraft.world.entity.LivingEntity;
//import net.minecraft.world.level.Level;
//import net.minecraft.world.phys.Vec3;
//
//import java.util.List;
//
//
//public class SanctionEnergyBeamEntity1 extends Entity {
//    public SanctionEnergyBeamEntity1(EntityType<? extends SanctionEnergyBeamEntity1> type, Level world, LivingEntity caster, double x, double y, double z, float yaw, float pitch, int duration, float damage, float Hpdamage) {
//        super(type, world, caster, x, y, z, yaw, pitch, duration, damage, Hpdamage);
//    }
//    public SanctionEnergyBeamEntity1(EntityType<? extends SanctionEnergyBeamEntity1> type, Level world) {
//        super(type, world);
//        noCulling = true;
//    }
//    @Override
//    protected void updateWithCaster() {
//            if (caster != null) {
//                double spawnX = caster.getX();
//                double spawnZ = caster.getZ();
//                double spawnY = caster.getY(0D) +0.5;
////                this.setYaw((float) ((caster.yHeadRot + 90) * Math.PI / 180.0d));
////                this.setPitch((float) (-caster.getXRot() * Math.PI / 180.0d));
//                this.setPos(spawnX, spawnY, spawnZ);
//            }
//    }
//    @Override
//    public void tick() {
//        super.tick();
//        if (on) {
//            if (timer < 3) timer += 1f;
//        } else {
//            if (timer > 0) timer -= 1f;
//        }
//        if (this.tickCount + 3 > getDuration()) {
//            on = false;
//        }
//        if (this.tickCount >= getDuration()) {
//            discard();
//        }
//        if (caster != null) {
//            updateWithCaster();
//            calculateEndPos();
//        }
//        prevCollidePosX = collidePosX;
//        prevCollidePosY = collidePosY;
//        prevCollidePosZ = collidePosZ;
//        prevYaw = renderYaw;
//        prevPitch = renderPitch;
//        xo = getX();
//        yo = getY();
//        zo = getZ();
//        if (tickCount == 1 && level().isClientSide) {
//            caster = (LivingEntity) level().getEntity(getCasterID());
//        }
//        if (caster != null) {
//            renderYaw = (float) ((caster.yHeadRot + 90.0d) * Math.PI / 180.0d);
//            renderPitch = (float) (-caster.getXRot() * Math.PI / 180.0d);
//        }
//        if (caster != null && !caster.isAlive()) discard();
//        this.calculateEndPos();
//        Attacking();
//    }
//    private void Attacking() {
//        List<LivingEntity> hit = raytraceEntities(level(), new Vec3(getX(), getY(), getZ()), new Vec3(endPosX, endPosY, endPosZ), false, true, true).entities;
//        if (!level().isClientSide) {
//            for (LivingEntity target : hit) {
//                if (caster != null) {
//                    target.invulnerableTime = 0;
//                    if (!this.caster.isAlliedTo(target) && target != caster) {
//                        boolean flag = target.hurt(YyyDamageTypes.EnergyBeamDamage(this, caster), (float) (this.getDamage() + target.getMaxHealth() * this.getHpDamage()));
//
//                        if (flag) {
//                            System.out.println("Attacking() called at tick " + tickCount);
//                            if (level().getRandom().nextFloat() < 0.8f) {
//                                target.setSecondsOnFire(5);
//                            }
//                            if (this.random.nextFloat() < 0.6f) {
//                                MobEffectInstance existing = target.getEffect(ModEffects.EFFECTMOLECULAR_DESTRUCTION.get());
//                                int level = 1;
//                                if (existing != null) {
//                                    level += existing.getAmplifier();
//                                    target.removeEffectNoUpdate(ModEffects.EFFECTMOLECULAR_DESTRUCTION.get());
//                                } else {
//                                    level--;
//                                }
//                                int amplifier = Mth.clamp(level, 0, 4);
//                                target.addEffect(new MobEffectInstance(ModEffects.EFFECTMOLECULAR_DESTRUCTION.get(), 300, amplifier));
//                            }
//                        }
//                    }
//                }
//            }
//        }
//    }
//}
