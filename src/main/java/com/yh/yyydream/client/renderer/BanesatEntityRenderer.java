package com.yh.yyydream.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.yh.yyydream.client.model.BanesatModel;
import com.yh.yyydream.entity.Monsters.BanesatEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;


public class BanesatEntityRenderer extends GeoEntityRenderer<BanesatEntity> {
    public BanesatEntityRenderer(EntityRendererProvider.Context context) {
        super(context, new BanesatModel());
        this.addRenderLayer(new BanesatEntityRenderer.GlowLayer(this));
        this.shadowRadius = 1.5F;
    }
    private static final ResourceLocation GLOW = new ResourceLocation("yyydream", "textures/entities/banesat_glow.png");

    @Override
    public RenderType getRenderType(BanesatEntity animatable, ResourceLocation texture, @Nullable MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityCutoutNoCull(texture);
    }

    @Override
    public void render(BanesatEntity entity, float entityYaw, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
        super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
    }
    private static class GlowLayer extends GeoRenderLayer<BanesatEntity> {

        public GlowLayer(GeoRenderer<BanesatEntity> renderer) {
            super(renderer);
        }
        @Override
        public void render(PoseStack poseStack,
                           BanesatEntity animatable,
                           BakedGeoModel bakedModel,
                           RenderType renderType,
                           MultiBufferSource bufferSource,
                           VertexConsumer buffer,
                           float partialTick,
                           int packedLight,
                           int packedOverlay) {

            RenderType glowRenderType = YdRenderTypes.getEnergyBeam(GLOW);

            getRenderer().reRender(
                    bakedModel,
                    poseStack,
                    bufferSource,
                    animatable,
                    glowRenderType,
                    bufferSource.getBuffer(glowRenderType),
                    partialTick,
                    packedLight,
                    packedOverlay,
                    1.0F, 1.0F, 1.0F, 1.0F
            );
        }
    }
}

