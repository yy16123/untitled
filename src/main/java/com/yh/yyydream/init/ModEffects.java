package com.yh.yyydream.init;

import com.yh.yyydream.Yyydream;
import com.yh.yyydream.effect.EffectMolecular_Destruction;
import com.yh.yyydream.effect.EffectYyy;
import net.minecraft.world.effect.MobEffect;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEffects {
    public static final DeferredRegister<MobEffect> EFFECTS =
            DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, Yyydream.MODID);
    public static final RegistryObject<MobEffect> EFFECTMOLECULAR_DESTRUCTION =
            EFFECTS.register("molecular_destruction", EffectMolecular_Destruction::new);
    public static final RegistryObject<MobEffect> EFFECTYYY =
            EFFECTS.register("yyy", EffectYyy::new);
}
