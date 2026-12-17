package com.yh.yyydream.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.yh.yyydream.Yyydream;
import com.yh.yyydream.client.model.DreadStarMeteorModel;
import com.yh.yyydream.entity.projectile.DreadstarMeteorEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;

public class DreadStarMeteorRenderer extends GeoEntityRenderer<DreadstarMeteorEntity> {
    public DreadStarMeteorRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new DreadStarMeteorModel());
        this.addRenderLayer(new GlowLayer(this, GLOW_TEXTURE_1, RenderType.eyes(GLOW_TEXTURE_1), 1.0F));
        this.addRenderLayer(new GlowLayer(this, GLOW_TEXTURE_2, YdRenderTypes.eyes(GLOW_TEXTURE_2), 0.9F));

        this.shadowRadius = 0.0F;
    }
    private static final ResourceLocation TRAIL_TEXTURE = new ResourceLocation("yyydream", "textures/particle/longtrail.png");
    private static final ResourceLocation GLOW_TEXTURE_1 = new ResourceLocation(Yyydream.MODID, "textures/entities/dreadstar/dsmeteorlight.png");
    private static final ResourceLocation GLOW_TEXTURE_2 = new ResourceLocation(Yyydream.MODID, "textures/entities/dreadstar/dsmeteorouter.png");
    @Override
    public RenderType getRenderType(DreadstarMeteorEntity animatable, ResourceLocation texture, @Nullable MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityCutoutNoCull(texture);
    }
    public static class GlowLayer extends GeoRenderLayer<DreadstarMeteorEntity> {
        private final ResourceLocation texture;
        private final float alpha;
        private final RenderType renderType;

        public GlowLayer(GeoRenderer<DreadstarMeteorEntity> renderer, ResourceLocation texture, RenderType renderType, float alpha) {
            super(renderer);
            this.texture = texture;
            this.renderType = renderType;
            this.alpha = alpha;
        }

        @Override
        public void render(PoseStack poseStack,
                           DreadstarMeteorEntity animatable,
                           BakedGeoModel bakedModel,
                           RenderType renderType,
                           MultiBufferSource bufferSource,
                           VertexConsumer buffer,
                           float partialTick,
                           int packedLight,
                           int packedOverlay) {
            getRenderer().reRender(
                    bakedModel,
                    poseStack,
                    bufferSource,
                    animatable,
                    this.renderType,
                    bufferSource.getBuffer(this.renderType),
                    partialTick,
                    packedLight,
                    packedOverlay,
                    1.0F, 1.0F, 1.0F, alpha
            );
        }
    }
    private void renderTrail(DreadstarMeteorEntity entityIn, float partialTicks, PoseStack poseStack, MultiBufferSource bufferIn, float trailR, float trailG, float trailB, float trailA, int packedLightIn) {
        int sampleSize = 10;
        float trailHeight = 0.4F;
        float trailZRot = 0;
        Vec3 topAngleVec = new Vec3(0, trailHeight, 0).zRot(trailZRot);
        Vec3 bottomAngleVec = new Vec3(0, -trailHeight, 0).zRot(trailZRot);
        Vec3 drawFrom = entityIn.getTrailPosition(0, partialTicks);
        PoseStack.Pose posestack$pose = poseStack.last();
        Matrix4f matrix4f = posestack$pose.pose();
        Matrix3f matrix3f = posestack$pose.normal();
        VertexConsumer vertexconsumer = bufferIn.getBuffer(YdRenderTypes.getLightTrailEffectyyy(TRAIL_TEXTURE));

        for (int samples = 0; samples < sampleSize; samples++) {
            Vec3 sample = entityIn.getTrailPosition(samples + 2, partialTicks);
            float u1 = samples / (float) sampleSize;
            float u2 = u1 + 1 / (float) sampleSize;

            addVertex(vertexconsumer, matrix4f,matrix3f, drawFrom, bottomAngleVec, trailR,trailG,trailB,u1, 1F, packedLightIn);
            addVertex(vertexconsumer, matrix4f,matrix3f, sample, bottomAngleVec,  trailR,trailG,trailB,u2,1F, packedLightIn);
            addVertex(vertexconsumer, matrix4f,matrix3f, sample, topAngleVec, trailR,trailG,trailB,u2,0F, packedLightIn);
            addVertex(vertexconsumer, matrix4f,matrix3f, drawFrom, topAngleVec, trailR,trailG,trailB, u1,0F, packedLightIn);

            drawFrom = sample;
        }
    }
    private void addVertex(VertexConsumer consumer, Matrix4f matrix, Matrix3f matrix3, Vec3 pos, Vec3 offset, float r, float g, float b, float u, float v, int light) {
        consumer.vertex(matrix,
                        (float) (pos.x + offset.x),
                        (float) (pos.y + offset.y),
                        (float) (pos.z + offset.z))
                .color(r, g, b, 0.7F)
                .uv(u, v)
                .overlayCoords(OverlayTexture.NO_OVERLAY)
                .uv2(light)
                .normal(matrix3,0.0F, 1.0F, 0.0F).endVertex();
    }
    @Override
    public void render(DreadstarMeteorEntity entity,
                       float entityYaw,
                       float partialTick,
                       PoseStack poseStack,
                       MultiBufferSource bufferSource,
                       int packedLight) {

        poseStack.pushPose();
        float scale = 1.0F;
        poseStack.scale(scale, scale, scale);

        super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
        poseStack.popPose();
        if (entity.level().isClientSide && entity.hasTrail()) {
            poseStack.pushPose();
            // 获取实体插值世界坐标
            double x = Mth.lerp(partialTick, entity.xOld, entity.getX());
            double y = Mth.lerp(partialTick, entity.yOld, entity.getY());
            double z = Mth.lerp(partialTick, entity.zOld, entity.getZ());
            poseStack.translate(-x, -y, -z);
            renderTrail(entity, partialTick, poseStack, bufferSource, 0.4431F, 0.0314F, 0.5412F, 1.0F, packedLight);
            poseStack.popPose();
        }
    }
}
