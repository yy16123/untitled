package com.yh.yyydream.init;

import com.mojang.serialization.Codec;
import com.yh.yyydream.Yyydream;
import com.yh.yyydream.client.particle.CircleExplodeParticleOption;
import com.yh.yyydream.client.particle.RingParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;


public class ModParticle {
    public static final DeferredRegister<ParticleType<?>> PARTICLE = DeferredRegister.create(ForgeRegistries.PARTICLE_TYPES, Yyydream.MODID);
    public static final RegistryObject<SimpleParticleType> DREADSTAR_EXPLOSION = PARTICLE.register("dreadstar_explosion", ()-> new SimpleParticleType(false));
    public static final RegistryObject<SimpleParticleType> DREADSTAR_BOMB_EXPLODE = PARTICLE.register("dreadstar_bomb_explode", () -> new SimpleParticleType(false));
    public static final RegistryObject<SimpleParticleType> DREADSTAR_GUN_SHOOT = PARTICLE.register("dreadstar_gun_shoot", () -> new SimpleParticleType(false));
    public static final RegistryObject<SimpleParticleType> DREADSTAR_BULLET_HIT = PARTICLE.register("dreadstar_bullet_hit", () -> new SimpleParticleType(false));
    public static final RegistryObject<SimpleParticleType> DREADSTAR_JUMP_HIT = PARTICLE.register("dreadstar_jump_hit", () -> new SimpleParticleType(false));
    public static final RegistryObject<ParticleType<CircleExplodeParticleOption>> CIRCLE_EXPLODE = PARTICLE.register("circle_explode", () -> new ParticleType<>(false, CircleExplodeParticleOption.DESERIALIZER) {
        @Override
        public Codec<CircleExplodeParticleOption> codec() {
            return CircleExplodeParticleOption.CODEC;
        }
    });
    public static final RegistryObject<ParticleType<RingParticleOptions>> RING = PARTICLE.register("ring_0", () -> new ParticleType<>(false,RingParticleOptions.DESERIALIZER)  {
        @Override
        public Codec<RingParticleOptions> codec() {
            return RingParticleOptions.CODEC;
        }
    });
}
