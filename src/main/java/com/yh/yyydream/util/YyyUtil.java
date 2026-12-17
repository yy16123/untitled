package com.yh.yyydream.util;


import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;


public class YyyUtil {
//    破盾
    public static void disableShield(Player player, int ticks) {
        if (!player.level().isClientSide) {
            if (player.isBlocking()) {
                player.getCooldowns().addCooldown(player.getUseItem().getItem(), ticks);
                player.stopUsingItem();
                player.level().broadcastEntityEvent(player, (byte)30);
            }
        }
    }
    public static void pounce(
            LivingEntity entity,
            int tick,
            int offset,
            float duration,
            boolean inversion,
            float speedModifier,
            float targetDistance
    ) {
        // 1. 方向：yaw + 90°
        double radians = Math.toRadians(entity.getYRot() + 90F);
        Vec3 pounceVec = new Vec3(Math.cos(radians), 0.0, Math.sin(radians)).normalize();

        // 2. tick 曲线
        float tickFactor = MathHelper.getTickFactor(tick - offset, duration, inversion);

        // 3. 距离因子
        float distFactor = MathHelper.getTickFactor(targetDistance, entity.getBbWidth(), false);

        // 4. 组合速度
        float exponent = 1.0F;
        float speedFactor = (float) Math.pow(tickFactor, exponent)
                * (float) Math.pow(2, -exponent * (1 - tickFactor))
                * distFactor;
        float speedMultiplier = speedModifier * speedFactor;

        // 5. 基础速度 = 移速属性 × 2，封顶 1.4 倍
        double baseValue = entity.getAttributeBaseValue(Attributes.MOVEMENT_SPEED) * 2F;
        double moveSpeed = Math.min(
                entity.getAttributeValue(Attributes.MOVEMENT_SPEED),
                baseValue + baseValue * 0.4
        );

        // 6. 设置水平速度，保留 y 分量
        entity.setDeltaMovement(
                pounceVec.x * moveSpeed * speedMultiplier,
                entity.getDeltaMovement().y,
                pounceVec.z * moveSpeed * speedMultiplier
        );
    }
}
