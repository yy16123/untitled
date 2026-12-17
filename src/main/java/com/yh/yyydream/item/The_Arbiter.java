package com.yh.yyydream.item;

import com.yh.yyydream.capabilities.ArbiterCapability;
import com.yh.yyydream.capabilities.CapabilityHandler;
import com.yh.yyydream.client.particle.RingParticleOptions;
import com.yh.yyydream.client.renderer.TheArbiterRenderer;
import com.yh.yyydream.util.CameraShake;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.renderer.GeoItemRenderer;

import javax.annotation.Nullable;
import java.util.List;
import java.util.function.Consumer;

public class The_Arbiter extends Mod_sword {
    //动作
    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
    }
    //构建
    public The_Arbiter(Tier tier, Properties properties) {
        super(tier, 12, -3.0F, 0.0, properties);
    }
    //常量
    @Override
    public boolean isDamageable(ItemStack stack) {
        return false;
    }
    //方法
    //事件监听
    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        float damage = (float) attacker.getAttributeValue(Attributes.ATTACK_DAMAGE);
        if (target.getHealth() < attacker.getHealth()) {
            damage *= 1.2F;
        }
        return target.hurt(target.damageSources().mobAttack(attacker), damage);
    }
    //释放技能
    @Override
    public InteractionResult useOn(UseOnContext context) {
        ItemStack stack = context.getItemInHand();
        Player player = context.getPlayer();
        if (player.getMainHandItem() == stack  && player.isShiftKeyDown()) {
            EarthQuake(context);
            player.getCooldowns().addCooldown(this, 120);
            return InteractionResult.SUCCESS;
        }
        return super.useOn(context);
    }
    //蓄力砸地
    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.BOW;
    }
    @Override
    public int getUseDuration(ItemStack stack) {
        return 72000;
    }
    @Override
    public InteractionResultHolder<ItemStack> use(Level world, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (player.getCooldowns().isOnCooldown(stack.getItem())) {
            return InteractionResultHolder.fail(stack);
        }
        player.startUsingItem(hand);
        return InteractionResultHolder.consume(stack);
    }
    @Override
    public void releaseUsing(ItemStack stack, Level level, LivingEntity entity, int timeLeft) {
        if (entity instanceof Player player) {
            if (player.getCooldowns().isOnCooldown(stack.getItem())) return;
            int elapsed = this.getUseDuration(stack) - timeLeft;
            if (elapsed >= 40) {
//                Vec3 vec3 = player.getDeltaMovement().add(player.getViewVector(1.0F).normalize().multiply(f, f * 0.15F, f));
//                player.setDeltaMovement(vec3.add(0, (player.onGround() ? 0.4F : 0.2F), 0));
                Vec3 look = player.getViewVector(1.0F);
                int minCharge = 40;
                int maxCharge = 80;
                float progress = Math.min((float)(elapsed - minCharge) / (maxCharge - minCharge), 1.0F);
                double easedProgress = Math.sin(progress * Math.PI / 2);
                double f = 1.0F + easedProgress * (2.6F - 1.0F);
                double vertical = 0.6 + easedProgress * (1.8 - 0.9);
                player.setDeltaMovement(look.x * f, vertical, look.z * f);
                player.hasImpulse = true;
                ArbiterCapability.IArbiterCapability cap = CapabilityHandler.getCapability(player, CapabilityHandler.ARBITER_CAPABILITY);
                if (cap != null) {
                    cap.setRush(true);
                    cap.setTimer(60);
                    cap.setChg(elapsed);
                }
                if (!level.isClientSide) {
                    player.getCooldowns().addCooldown(stack.getItem(), 300);
                }
            }
        }
    }
    @Override
    public void onUseTick(Level level, LivingEntity entity, ItemStack stack, int remainingUseDuration) {
        super.onUseTick(level, entity, stack, remainingUseDuration);
        if (level.isClientSide && entity instanceof Player player) {
            int usedTicks = this.getUseDuration(stack) - remainingUseDuration;
            int percent = Math.min(usedTicks, 80) * 100 / 80;
            player.displayClientMessage(Component.literal("§5progress: §f" + percent+"%"), true);
        }
    }
    //技能方法
    private void EarthQuake(UseOnContext context) {
        Player player = context.getPlayer();
        Level world = context.getLevel();
        double length = 8.0D;
        CameraShake.cameraShake(world, player.position(), 30, 0.1f, 0, 30);
        Vec3 eyePos = player.getEyePosition(1.0F);
        Vec3 lookVec = new Vec3(player.getLookAngle().x, 0, player.getLookAngle().z).normalize();
        AABB searchBox = player.getBoundingBox().inflate(length, 5.0F, length);
        List<LivingEntity> entities = world.getEntitiesOfClass(LivingEntity.class, searchBox);
        List<LivingEntity> targets = entities.stream()
                .filter(e -> e != player)
                .filter(LivingEntity::isAlive)
                .filter(e -> {
                    Vec3 toEntity = e.getPosition(1.0F).subtract(eyePos).normalize();
                    return lookVec.dot(toEntity) > 0.85;
                })
                .toList();
        float damage = (float) player.getAttributeValue(Attributes.ATTACK_DAMAGE) * 1;
        for (LivingEntity target : targets) {
            target.hurt(target.damageSources().playerAttack(player), damage);
        }
        if (world.isClientSide) {
            float f = Mth.cos(player.yHeadRot * ((float) Math.PI / 180F));
            float f1 = Mth.sin(player.yHeadRot * ((float) Math.PI / 180F));
            double theta = (player.yHeadRot) * (Math.PI / 180);
            theta += Math.PI / 2;
            double vecX = Math.cos(theta);
            double vecZ = Math.sin(theta);
            world.addParticle(new RingParticleOptions(0f, (float) Math.PI / 2f, 20, 198, 21, 219, 0.8F, 15, false, 1),
                    player.getX() + 2 * vecX + f * 0,
                    player.getY() + 0.2f,
                    player.getZ() + 2 * vecZ + f1 * 0,
                    0, 0, 0);
            world.addParticle(new RingParticleOptions(0f, (float) Math.PI / 2f, 28, 198, 21, 219, 0.8F, 18, false, 1),
                    player.getX() + 4.5 * vecX + f * 0,
                    player.getY() + 0.2f,
                    player.getZ() + 4.5 * vecZ + f1 * 0,
                    0, 0, 0);
            world.addParticle(new RingParticleOptions(0f, (float) Math.PI / 2f, 36, 198, 21, 219, 0.8F, 21, false, 1),
                    player.getX() + 7 * vecX + f * 0,
                    player.getY() + 0.2f,
                    player.getZ() + 7 * vecZ + f1 * 0,
                    0, 0, 0);
        }
    }
    //文本描述
    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level worldIn, List<Component> tooltip, TooltipFlag flagIn) {
        tooltip.add(Component.translatable("item.yyydream.the_arbiter1").withStyle(ChatFormatting.GRAY));
        tooltip.add(Component.translatable("item.yyydream.the_arbiter2").withStyle(ChatFormatting.GRAY));
        tooltip.add(Component.translatable("item.yyydream.the_arbiter3").withStyle(ChatFormatting.GRAY));
        super.appendHoverText(stack, worldIn, tooltip, flagIn);
    }
    //决定渲染
    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            @Override
            public GeoItemRenderer<?> getCustomRenderer() {
                return new TheArbiterRenderer();
            }
        });
    }
}