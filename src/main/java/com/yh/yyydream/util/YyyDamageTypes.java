package com.yh.yyydream.util;

import com.yh.yyydream.Yyydream;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public class YyyDamageTypes {
    public static final ResourceKey<DamageType> ENERGY_BEAM = ResourceKey.create(Registries.DAMAGE_TYPE, new ResourceLocation(Yyydream.MODID,"energy_beam"));


    public static DamageSource EnergyBeamDamage(Entity attacker, LivingEntity caster) {return new DamageSource(attacker.level().registryAccess().registry(Registries.DAMAGE_TYPE).get().getHolderOrThrow(ENERGY_BEAM), attacker, caster);}
}
