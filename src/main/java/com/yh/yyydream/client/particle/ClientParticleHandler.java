package com.yh.yyydream.client.particle;

import com.yh.yyydream.Yyydream;
import com.yh.yyydream.init.ModParticle;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Yyydream.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientParticleHandler {
    @SubscribeEvent
    public static void onRegisterParticleProviders(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(ModParticle.DREADSTAR_EXPLOSION.get(),
                DreadstarExplosionParticle.Factory::new);
        event.registerSpriteSet(ModParticle.CIRCLE_EXPLODE.get(),
                CircleExplodeParticle.Provider::new);
        event.registerSpriteSet(ModParticle.RING.get(),
                RingParticle.RingFactory::new);
        event.registerSpriteSet(ModParticle.DREADSTAR_BOMB_EXPLODE.get(),
                CustomExplosionParticle.DsbombFactory::new);
        event.registerSpriteSet(ModParticle.DREADSTAR_GUN_SHOOT.get(),
                CustomExplosionParticle.DsgunshootFactory::new);
        event.registerSpriteSet(ModParticle.DREADSTAR_BULLET_HIT.get(),
                CustomExplosionParticle.DsbullethitFactory::new);
        event.registerSpriteSet(ModParticle.DREADSTAR_JUMP_HIT.get(),
                CustomExplosionParticle.DsjumpFactory::new);
    }
}
