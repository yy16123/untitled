package com.yh.yyydream.item;

import com.yh.yyydream.client.renderer.TheSanctionRenderer;
import com.yh.yyydream.entity.projectile.SanctionEnergyBeamEntity;
import com.yh.yyydream.init.ModEntities;
import com.yh.yyydream.util.CameraShake;
import com.yh.yyydream.util.YyyAnimationController;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.renderer.GeoItemRenderer;

import javax.annotation.Nullable;
import java.util.Random;
import java.util.List;
import java.util.function.Consumer;

public class The_Sanction extends Mod_sword {
    //动作
    public static final RawAnimation NEW = RawAnimation.begin().thenPlay("new");
    public static final RawAnimation BEAM = RawAnimation.begin().thenLoop("beam");
    public static final RawAnimation BEAMEND = RawAnimation.begin().thenPlay("beamend");
    public static final RawAnimation SHOOT = RawAnimation.begin().thenPlay("shoot");
    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "idle", 0, event -> {
            Player player = Minecraft.getInstance().player;
            if (player != null) {
                ItemStack stack = player.getMainHandItem();
                if (!(stack.getItem() instanceof The_Sanction)) {
                    stack = player.getOffhandItem();
                }
                if (stack.getItem() instanceof The_Sanction) {
                    float speed = 0.2f + (getEnergy(stack) / 100.0f) * 1.3f;
                    event.getController().setAnimationSpeed(speed);
                }
            }
            event.setAnimation(NEW);
            return PlayState.CONTINUE;
        }));
        controllers.add(new YyyAnimationController<>(this, "beamability", 0, event -> {
            Player player = Minecraft.getInstance().player;
            if (player == null) return PlayState.STOP;
            ItemStack stack = player.getUseItem();
            if (!(stack.getItem() instanceof The_Sanction)) return PlayState.STOP;
            if (player.getCooldowns().isOnCooldown(stack.getItem())) {
                return PlayState.STOP;
            }
            if (getEnergy(stack) < MAX_ENERGY) {
                return PlayState.STOP;
            }

            int ticks = stack.getUseDuration() - player.getUseItemRemainingTicks();
            if (ticks > 30) ticks = 30;

            if (ticks > 0 && ticks < 30) {
                event.setAndContinue(BEAM);
                return PlayState.CONTINUE;
            } else if (ticks == 30) {
                event.setAndContinue(BEAMEND);
                return PlayState.CONTINUE;
            }
            return PlayState.STOP;

        }));
        controllers.add(new AnimationController<>(this, "attack", 0, state -> PlayState.CONTINUE)
                .triggerableAnim("shoot", SHOOT));
    }
    //构建
    public The_Sanction(Tier tier, Properties properties) {
        super(tier, 11, -2.6F, 1.0, properties);
    }
    //常量
    @Override
    public boolean isDamageable(ItemStack stack) {
        return false;
    }
    private static final String ENERGY_TAG = "TheSanctionEnergy";
    private static final String CHARGE_TAG = "Charged";
    private static final int MAX_ENERGY = 100;
    private static final int[] ENERGY_GAIN_VALUES = {10, 15, 20, 25};
    private final Random random = new Random();
    private final Random random1 = new Random();
    //方法
    public static void setEnergy(ItemStack stack, int energy) {
        energy = Math.min(MAX_ENERGY, Math.max(0, energy));
        stack.getOrCreateTag().putInt(ENERGY_TAG, energy);
    }
    public static int getEnergy(ItemStack stack) {
        CompoundTag tag = stack.getTag();
        return tag == null ? 0 : tag.getInt(ENERGY_TAG);
    }
    public static void addEnergy(ItemStack stack) {
        int gain = ENERGY_GAIN_VALUES[new Random().nextInt(ENERGY_GAIN_VALUES.length)];
        int current = getEnergy(stack);
        setEnergy(stack, current + gain);
    }
    public static boolean getCharged(ItemStack stack) {
        CompoundTag tag = stack.getTag();
        return tag != null && tag.getBoolean(CHARGE_TAG);
    }
    //事件监听
    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        boolean hurt = super.hurtEnemy(stack, target, attacker);
        if (hurt && !attacker.level().isClientSide) {
            if (stack.getOrCreateTag().getBoolean(CHARGE_TAG)) {
                stack.getOrCreateTag().putBoolean(CHARGE_TAG, false);
                if (attacker instanceof Player player) {
                    player.getCooldowns().addCooldown(stack.getItem(), 100);
                }
            }
            else {
                //攻击加能量
                if (attacker instanceof Player player) {
                    if ((player.getAttackStrengthScale(0.0f) >= 0.7)) {
                        addEnergy(stack);
                    }
                }
            }
        }
        return hurt;
    }
    //充能技能
    public void WeaponCharge(Level level, Player player, ItemStack stack) {
        if (level.isClientSide) return;
        if (getEnergy(stack) < 30) return;
        if (getCharged(stack)) return;
        if (player.getCooldowns().isOnCooldown(stack.getItem())) return;
        setEnergy(stack, getEnergy(stack) - 30);
        stack.getOrCreateTag().putBoolean(CHARGE_TAG, true);
    }
    //蓄力激光
    @Override
    public InteractionResultHolder<ItemStack> use(Level world, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (getEnergy(stack) < MAX_ENERGY) {
            return InteractionResultHolder.fail(stack);
        }
        if (getCharged(stack)) {
            return InteractionResultHolder.fail(stack);
        }
        if (player.getCooldowns().isOnCooldown(stack.getItem())) {
            return InteractionResultHolder.fail(stack);
        }
        player.startUsingItem(hand);
        return InteractionResultHolder.consume(stack);
    }
    @Override
    public int getUseDuration(ItemStack stack) {
        return 72000;
    }
//    @Override
//    public UseAnim getUseAnimation(ItemStack stack) {
//        return UseAnim.BOW;
//    }
    @Override
    public void releaseUsing(ItemStack stack, Level level, LivingEntity entity, int timeLeft) {
        if (!level.isClientSide && entity instanceof Player player) {
            if (player.getCooldowns().isOnCooldown(stack.getItem())) return;
            if (!player.getCooldowns().isOnCooldown(stack.getItem())) {
                player.getCooldowns().addCooldown(stack.getItem(), 40);
            }
            int elapsed = this.getUseDuration(stack) - timeLeft;
            if (elapsed >= 30) {
                    // 生成激光，减少能量
                    setEnergy(stack, 0);
                    long animId = GeoItem.getOrAssignId(stack, (ServerLevel) level);
                    triggerAnim(player, animId, "attack", "shoot");
                    CameraShake.cameraShake(player.level(), player.position(), 12.0F, 0.3F, 0, 20);
                    float yaw = (float) ((player.yHeadRot + 90) * Math.PI / 180);
                    float pitch = (float) (-player.getXRot() * Math.PI / 180);
                    //
                    float yawRad = (float) Math.toRadians(player.yHeadRot);
                    float forwardX = - (float) Math.sin(yawRad);
                    float forwardZ = (float) Math.cos(yawRad);
                    float rightX = (float) Math.cos(yawRad);
                    float rightZ = (float) Math.sin(yawRad);
                    float rightOffset = -0.2f;
                    float forwardOffset = 0.25f;
                    double spawnX = player.getX() + rightX * rightOffset + forwardX * forwardOffset;
                    double spawnZ = player.getZ() + rightZ * rightOffset + forwardZ * forwardOffset;
                    //
                    SanctionEnergyBeamEntity beam = new SanctionEnergyBeamEntity(ModEntities.SANCTION_ENERGY_BEAM.get(), level, player, spawnX, player.getY()+1.35, spawnZ, yaw, pitch, 20, 5.0f, 0.01f);
                    level.addFreshEntity(beam);
                    player.getCooldowns().addCooldown(stack.getItem(), 400);
            }
        }
    }
    @Override
    public void onUseTick(Level level, LivingEntity entity, ItemStack stack, int remainingUseDuration) {
        super.onUseTick(level, entity, stack, remainingUseDuration);
        if (level.isClientSide && entity instanceof Player player) {
            int usedTicks = this.getUseDuration(stack) - remainingUseDuration;
            int percent = Math.min(usedTicks, 30) * 100 / 30;
            player.displayClientMessage(Component.literal("§5progress: §f" + percent+"%"), true);
            if (player.getTicksUsingItem() % 3 == 0) {
                attractCritParticles(player, 5, 4, 0, 0, 5, 1.5f, 0.075f);
                attractCritParticles(player, 5, 4, 0, 0, 3, 1.5f, 0.075f);
                attractCritParticles(player, 5, 4, 0, 0, 2, 1.5f, 0.075f);
            }
        }
    }
    //粒子聚集
    private void attractCritParticles(Player player, int cap, int reps, float vec, float offset,
                                      float startY, float endY, float velocity) {
        float yBodyRot = player.yBodyRot;
        float f = Mth.cos(yBodyRot * ((float) Math.PI / 180F));
        float f1 = Mth.sin(yBodyRot * ((float) Math.PI / 180F));
        double theta = (yBodyRot) * (Math.PI / 180);
        theta += Math.PI / 2;
        double vecX = Math.cos(theta);
        double vecZ = Math.sin(theta);

        int rX = random1.nextInt(-cap, cap);
        int rZ = random1.nextInt(-cap, cap);

        float f2 = (this.random.nextFloat() - 0F) * 0.5F;
        double d1 = player.getX() + rX;
        double d2 = player.getY() + startY + f2;
        double d3 = player.getZ() + rZ;

        Vec3 vec3 = new Vec3(d1, d2, d3);
        Vec3 vec4 = new Vec3(player.getX() + vec * vecX + f * offset,
                player.getY() + endY,
                player.getZ() + vec * vecZ + f1 * offset);
        Vec3 vf = vec4.subtract(vec3);
        Vec3 v = vf.scale(velocity);

        for (int i = 0; i <= reps; i++) {
            player.level().addParticle(ParticleTypes.CRIT, d1, d2, d3, v.x, v.y, v.z);
        }
    }
    //文本描述
    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level worldIn, List<Component> tooltip, TooltipFlag flagIn) {
        tooltip.add(Component.translatable("item.yyydream.the_sanction1").withStyle(ChatFormatting.GRAY));
        tooltip.add(Component.translatable("item.yyydream.the_sanction2").withStyle(ChatFormatting.GRAY));
        super.appendHoverText(stack, worldIn, tooltip, flagIn);
    }
    //决定渲染
    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            @Override
            public GeoItemRenderer<?> getCustomRenderer() {
                return new TheSanctionRenderer();
            }
        });
    }
}