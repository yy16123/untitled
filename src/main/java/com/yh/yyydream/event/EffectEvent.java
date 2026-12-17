package com.yh.yyydream.event;


import com.yh.yyydream.Yyydream;
import com.yh.yyydream.init.ModEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.client.event.ComputeFovModifierEvent;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.living.LivingHealEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Yyydream.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class EffectEvent {

    @SubscribeEvent
    public static void onLivingDamage(LivingDamageEvent event) {
        LivingEntity target = event.getEntity();
        if (target.hasEffect(ModEffects.EFFECTMOLECULAR_DESTRUCTION.get())) {
            MobEffectInstance effect = target.getEffect(ModEffects.EFFECTMOLECULAR_DESTRUCTION.get());
            if (effect != null) {
                float original = event.getAmount();
                int i = effect.getAmplifier() + 1;
                original += event.getAmount() * (0.1F * i);
                event.setAmount(original);
            }
        }
    }
    @SubscribeEvent
    public static void onLivingHeal(LivingHealEvent event) {
        LivingEntity entity = event.getEntity();
        MobEffectInstance effect = entity.getEffect(ModEffects.EFFECTMOLECULAR_DESTRUCTION.get());
        if (effect != null) {
            int i = effect.getAmplifier() + 1;
            float reduction = 0.2f * (i);
            float original = event.getAmount() * (1 - reduction);
            if (original < 0) original = 0;
            event.setAmount(original);
        }
    }
    @SubscribeEvent
    public static void FovEvent(ComputeFovModifierEvent event) {
        Player player = event.getPlayer();
        MobEffectInstance effect = player.getEffect(ModEffects.EFFECTYYY.get());
        if (effect != null && player.level().isClientSide) {
            event.setNewFovModifier(1.0F);
        }
    }
    @SubscribeEvent
    public static void onLivingJump(LivingEvent.LivingJumpEvent event) {
        LivingEntity entity = event.getEntity();
        MobEffectInstance effect = entity.getEffect(ModEffects.EFFECTYYY.get());
        if (effect != null) {
            entity.setDeltaMovement(entity.getDeltaMovement().x, 0, entity.getDeltaMovement().z);
        }
    }
}