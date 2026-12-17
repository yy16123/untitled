package com.yh.yyydream.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.yh.yyydream.client.model.TheArbiterModel;
import com.yh.yyydream.item.The_Arbiter;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;
import software.bernie.geckolib.renderer.layer.AutoGlowingGeoLayer;

public class TheArbiterRenderer extends GeoItemRenderer<The_Arbiter> {
    public TheArbiterRenderer() {
        super(new TheArbiterModel());
        this.addRenderLayer(new TheArbiterRenderer.CustomGlowingGeoLayer(this));
    }
    @Override
    public RenderType getRenderType(The_Arbiter animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return super.getRenderType(animatable, texture, bufferSource, partialTick);
    }
    private class CustomGlowingGeoLayer extends AutoGlowingGeoLayer<The_Arbiter> {
        public CustomGlowingGeoLayer(GeoItemRenderer<The_Arbiter> renderer) {
            super(renderer);
        }

        @Override
        public void render(PoseStack poseStack, The_Arbiter animatable, BakedGeoModel bakedModel,
                           RenderType renderType, MultiBufferSource bufferSource, VertexConsumer buffer,
                           float partialTick, int packedLight, int packedOverlay) {
            RenderType eyesRenderType = YdRenderTypes.getEnergyBeam(new ResourceLocation("yyydream", "textures/item/weapon/the_arbiter_glowmask.png"));
            getRenderer().reRender(bakedModel, poseStack, bufferSource, animatable, eyesRenderType,
                    bufferSource.getBuffer(eyesRenderType), partialTick, packedLight, packedOverlay,
                    1, 1, 1, 1);
        }
    }
}