package com.yh.yyydream.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

public class EffectMolecular_Destruction extends MobEffect {
    public EffectMolecular_Destruction() {
        super(MobEffectCategory.HARMFUL, 0xc615db);
    }
    @Override
    public void applyEffectTick(LivingEntity living, int amplifier) {
        if (!living.level().isClientSide) {
        }
    }
    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}
