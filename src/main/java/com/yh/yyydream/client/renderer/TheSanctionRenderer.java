package com.yh.yyydream.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.yh.yyydream.client.model.TheSanctionModel;
import com.yh.yyydream.item.The_Sanction;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;
import software.bernie.geckolib.renderer.layer.AutoGlowingGeoLayer;

public class TheSanctionRenderer extends GeoItemRenderer<The_Sanction> {
    public TheSanctionRenderer() {
        super(new TheSanctionModel());
        this.addRenderLayer(new CustomGlowingGeoLayer(this));
        this.addRenderLayer(new ChargedGeoLayer(this));
    }
    @Override
    public RenderType getRenderType(The_Sanction animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return super.getRenderType(animatable, texture, bufferSource, partialTick);
    }
    private class CustomGlowingGeoLayer extends AutoGlowingGeoLayer<The_Sanction> {
        public CustomGlowingGeoLayer(GeoItemRenderer<The_Sanction> renderer) {
            super(renderer);
        }

        @Override
        public void render(PoseStack poseStack, The_Sanction animatable, BakedGeoModel bakedModel,
                           RenderType renderType, MultiBufferSource bufferSource, VertexConsumer buffer,
                           float partialTick, int packedLight, int packedOverlay) {
            RenderType eyesRenderType = YdRenderTypes.getEnergyBeam(new ResourceLocation("yyydream", "textures/item/weapon/the_sanction_glowmask.png"));
            ItemStack stack = getCurrentItemStack();
            if (stack == null) return;
            int energy = The_Sanction.getEnergy(stack);
            float factor = energy / 100.0f;
            float r = 0.1f + 0.9f * factor;
            float a = 1 - 0.13f * factor;
            getRenderer().reRender(bakedModel, poseStack, bufferSource, animatable, eyesRenderType,
                    bufferSource.getBuffer(eyesRenderType), partialTick, packedLight, packedOverlay,
                    r, r, r, a);
        }
    }
    private class ChargedGeoLayer extends AutoGlowingGeoLayer<The_Sanction> {
        public ChargedGeoLayer(GeoItemRenderer<The_Sanction> renderer) {
            super(renderer);
        }

        @Override
        public void render(PoseStack poseStack, The_Sanction animatable, BakedGeoModel bakedModel,
                           RenderType renderType, MultiBufferSource bufferSource, VertexConsumer buffer,
                           float partialTick, int packedLight, int packedOverlay)
        {
            ItemStack stack = getCurrentItemStack();
            if (stack == null || !The_Sanction.getCharged(stack)) {
                return;
            }
            RenderType eyesRenderType = RenderType.eyes(new ResourceLocation("yyydream", "textures/item/weapon/the_sanction_charged.png"));
            float strength = 0.70f + 0.28f * (float) Math.sin(System.currentTimeMillis() * 0.003);
            getRenderer().reRender(bakedModel, poseStack, bufferSource, animatable, eyesRenderType,
                    bufferSource.getBuffer(eyesRenderType), partialTick, packedLight, packedOverlay,
                    strength, strength, strength, 1.0f);
        }
    }
}