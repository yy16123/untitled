package com.yh.yyydream.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.yh.yyydream.client.model.ForgingPressModel;
import com.yh.yyydream.client.model.SlasherModel;
import com.yh.yyydream.entity.Monsters.ForgingPressEntity;
import com.yh.yyydream.entity.Monsters.SlasherEntity;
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


public class SlasherEntityRenderer extends GeoEntityRenderer<SlasherEntity> {
    public SlasherEntityRenderer(EntityRendererProvider.Context context) {
        super(context, new SlasherModel());
        this.addRenderLayer(new SlasherEntityRenderer.GlowLayer(this));
        this.shadowRadius = 1.0F;
    }
    private static final ResourceLocation GLOW = new ResourceLocation("yyydream", "textures/entities/slasher_glow.png");
    @Override
    public RenderType getRenderType(SlasherEntity animatable, ResourceLocation texture, @Nullable MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityCutoutNoCull(texture);
    }

    @Override
    public void render(SlasherEntity entity, float entityYaw, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
        super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
    }
    private static class GlowLayer extends GeoRenderLayer<SlasherEntity> {

        public GlowLayer(GeoRenderer<SlasherEntity> renderer) {
            super(renderer);
        }
        @Override
        public void render(PoseStack poseStack,
                           SlasherEntity animatable,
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

