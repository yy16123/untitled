package com.yh.yyydream.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.yh.yyydream.client.model.WanderModel;
import com.yh.yyydream.entity.Monsters.WanderEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;


public class WanderEntityRenderer extends GeoEntityRenderer<WanderEntity> {
    public WanderEntityRenderer(EntityRendererProvider.Context context) {
        super(context, new WanderModel());
        this.addRenderLayer(new WanderEntityRenderer.GlowLayer(this));
        this.shadowRadius = 0.7F;
    }
    private static final ResourceLocation GLOW = new ResourceLocation("yyydream", "textures/entities/wander_glow.png");
    @Override
    public RenderType getRenderType(WanderEntity animatable, ResourceLocation texture, @Nullable MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityCutoutNoCull(texture);
    }

    @Override
    public void render(WanderEntity entity, float entityYaw, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
        super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
    }
    private static class GlowLayer extends GeoRenderLayer<WanderEntity> {

        public GlowLayer(GeoRenderer<WanderEntity> renderer) {
            super(renderer);
        }
        @Override
        public void render(PoseStack poseStack,
                           WanderEntity animatable,
                           BakedGeoModel bakedModel,
                           RenderType renderType,
                           MultiBufferSource bufferSource,
                           VertexConsumer buffer,
                           float partialTick,
                           int packedLight,
                           int packedOverlay) {

            RenderType glowRenderType = YdRenderTypes.YDEyes(GLOW);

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

