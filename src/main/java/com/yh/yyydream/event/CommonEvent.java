package com.yh.yyydream.event;


import com.yh.yyydream.Yyydream;
import com.yh.yyydream.capabilities.ArbiterCapability;
import com.yh.yyydream.capabilities.CapabilityHandler;
import com.yh.yyydream.init.ModEffects;
import com.yh.yyydream.item.The_Sanction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Yyydream.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class CommonEvent {

    @SubscribeEvent
    //thesanction充能增伤
    public static void onLivingHurt(LivingDamageEvent event) {
        LivingEntity target = event.getEntity();
        if (event.getSource().getDirectEntity() instanceof Player player) {
            ItemStack stack = player.getMainHandItem();
            if (stack.getItem() instanceof The_Sanction) {
                CompoundTag tag = stack.getTag();
                if (tag != null && tag.getBoolean("Charged")) {
                    //伤害提升
                    float newAmount = event.getAmount() * 1.5f;
                    event.setAmount(newAmount);
                    //施加分子破坏
                    MobEffectInstance existing = target.getEffect(ModEffects.EFFECTMOLECULAR_DESTRUCTION.get());
                    int Level = 1;
                    int Duration = 6 * 20 + (target.getRandom().nextInt(5) * 20);
                    if (existing != null) {
                        Level = Math.min(existing.getAmplifier() + 1, 4);
                        Duration = existing.getDuration() + 5 * 20;
                    }
                    target.removeEffect(ModEffects.EFFECTMOLECULAR_DESTRUCTION.get());
                    target.addEffect(new MobEffectInstance(ModEffects.EFFECTMOLECULAR_DESTRUCTION.get(), Duration, Level));
                }
            }
        }
    }
    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase == TickEvent.Phase.END && !event.player.level().isClientSide) {
            ArbiterCapability.IArbiterCapability cap =
                    CapabilityHandler.getCapability(event.player, CapabilityHandler.ARBITER_CAPABILITY);
            if (cap != null) {
                cap.tick(event.player);
            }
        }
    }
}