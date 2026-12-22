package com.yh.yyydream.event;

import com.yh.yyydream.Yyydream;
import com.yh.yyydream.client.model.entity.Dreadstar_Model;
import com.yh.yyydream.client.model.entity.Forging_Press_Model;
import com.yh.yyydream.client.model.entity.Slasher_Model;
import com.yh.yyydream.client.model.projectile.Dsbullet_Model;
import com.yh.yyydream.client.render.entity.Forging_Press_Renderer;
import com.yh.yyydream.client.render.entity.Slasher_Renderer;
import com.yh.yyydream.client.render.projectile.DreadStarBullet_Renderer;
import com.yh.yyydream.client.render.entity.Dreadstar_Renderer;
import com.yh.yyydream.client.renderer.*;
import com.yh.yyydream.init.ModEntities;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

import static com.yh.yyydream.Yyydream.PROXY;

@Mod.EventBusSubscriber(modid = Yyydream.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ModEventBusClientEvents {
    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        PROXY.clientInit();
        //生物

        EntityRenderers.register(ModEntities.CAMERA_SHAKE.get(), CameraShakeRenderer::new);
        EntityRenderers.register(ModEntities.DREADSTAR_BULLET.get(), DreadStarBullet_Renderer::new);
        EntityRenderers.register(ModEntities.DREADSTAR_BOMB.get(), DreadStarBombRenderer::new);
        EntityRenderers.register(ModEntities.DREADSTAR_METEOR.get(), DreadStarMeteorRenderer::new);
        EntityRenderers.register(ModEntities.SANCTION_ENERGY_BEAM.get(), SanctionEnergyBeamEntityRenderer::new);
        EntityRenderers.register(ModEntities.FORGING_PRESS.get(), Forging_Press_Renderer::new);
        EntityRenderers.register(ModEntities.WANDER.get(), WanderEntityRenderer::new);
        EntityRenderers.register(ModEntities.SLASHER.get(), Slasher_Renderer::new);
        EntityRenderers.register(ModEntities.BANESAT.get(), BanesatEntityRenderer::new);
        EntityRenderers.register(ModEntities.BANESAT_BEAM.get(), BanesatBeamEntityRenderer::new);
        EntityRenderers.register(ModEntities.DREADSTAR.get(), Dreadstar_Renderer::new);
    }
    @SubscribeEvent
    public static void RegisterModelLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(Dreadstar_Model.LAYER_LOCATION, Dreadstar_Model::createBodyLayer);
        event.registerLayerDefinition(Dsbullet_Model.LAYER_LOCATION, Dsbullet_Model::createBodyLayer);
        event.registerLayerDefinition(Slasher_Model.LAYER_LOCATION, Slasher_Model::createBodyLayer);
        event.registerLayerDefinition(Forging_Press_Model.LAYER_LOCATION, Forging_Press_Model::createBodyLayer);
    }
    public void clientInit() {

    }
}
