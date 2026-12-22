package com.yh.yyydream.client.render.projectile;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yh.yyydream.client.model.projectile.Dsbullet_Model;
import com.yh.yyydream.client.renderer.YdRenderTypes;
import com.yh.yyydream.entity.projectile.DreadstarBulletEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix3f;
import org.joml.Matrix4f;

public class DreadStarBullet_Renderer extends EntityRenderer<DreadstarBulletEntity> {

    private static final ResourceLocation TRAIL_TEXTURE = new ResourceLocation("yyydream", "textures/particle/trail.png");
    private static final ResourceLocation BULLET_TEXTURE = new ResourceLocation("yyydream", "textures/entities/dreadstar/dsbullet.png");
    private final Dsbullet_Model model;
    public DreadStarBullet_Renderer(EntityRendererProvider.Context renderManager) {
        super(renderManager);
        this.model = new Dsbullet_Model(renderManager.bakeLayer(Dsbullet_Model.LAYER_LOCATION));
        this.shadowRadius = 0.0F;
    }
    @Override
    public ResourceLocation getTextureLocation(DreadstarBulletEntity entity) {
        return BULLET_TEXTURE;
    }
    @Override
    public void render(DreadstarBulletEntity entity,
                       float entityYaw,
                       float partialTick,
                       PoseStack poseStack,
                       MultiBufferSource bufferSource,
                       int packedLight) {

        poseStack.pushPose();
        float scale = 1.3F;
        poseStack.scale(scale, scale, scale);
        Vec3 motion = entity.getDeltaMovement();
        if (motion.lengthSqr() > 0.0001) {

            Vec3 direction = motion.normalize();

            float yaw = (float)Math.atan2(direction.x, direction.z);
            float pitch = (float)-Math.asin(direction.y);

            poseStack.mulPose(Axis.YP.rotation(yaw));
            poseStack.mulPose(Axis.XP.rotation(pitch));

        }
        this.model.setupAnim(entity, 0F, 0F, entity.tickCount + partialTick, entity.getYRot(), entity.getXRot());
        VertexConsumer consumer = bufferSource.getBuffer(RenderType.entityCutout(BULLET_TEXTURE));
        this.model.renderToBuffer(poseStack, consumer, packedLight, OverlayTexture.NO_OVERLAY, 1F, 1F, 1F, 1F);
        poseStack.popPose();

        if (entity.level().isClientSide && entity.hasTrail()) {
            poseStack.pushPose();
            // 获取实体插值世界坐标
            double x = Mth.lerp(partialTick, entity.xOld, entity.getX());
            double y = Mth.lerp(partialTick, entity.yOld, entity.getY());
            double z = Mth.lerp(partialTick, entity.zOld, entity.getZ());
            poseStack.translate(-x, -y, -z);
            renderTrail(entity, partialTick, poseStack, bufferSource, 0.2902F, 0.0588F, 0.4549F, 1.0F, packedLight);
            poseStack.popPose();
        }
    }
    private void renderTrail(DreadstarBulletEntity entityIn, float partialTicks, PoseStack poseStack, MultiBufferSource bufferIn, float trailR, float trailG, float trailB, float trailA, int packedLightIn) {
        int sampleSize = 5;
        float trailHeight = 0.3F;
        float trailZRot = 0;
        Vec3 topAngleVec = new Vec3(0, trailHeight-0.04, 0).zRot(trailZRot);
        Vec3 bottomAngleVec = new Vec3(0, -trailHeight-0.04, 0).zRot(trailZRot);
        Vec3 drawFrom = entityIn.getTrailPosition(0, partialTicks);
        PoseStack.Pose posestack$pose = poseStack.last();
        Matrix4f matrix4f = posestack$pose.pose();
        Matrix3f matrix3f = posestack$pose.normal();
        VertexConsumer vertexconsumer = bufferIn.getBuffer(YdRenderTypes.getLightTrailEffect(TRAIL_TEXTURE));
        float rTail = 0.69F, gTail = 0.26F, bTail = 0.93F;
        for (int samples = 0; samples < sampleSize; samples++) {
            Vec3 sample = entityIn.getTrailPosition(samples + 2, partialTicks);
            float factor = (float) samples / sampleSize;
            float r = trailR * (1 - factor) + rTail * factor;
            float g = trailG * (1 - factor) + gTail * factor;
            float b = trailB * (1 - factor) + bTail * factor;
            float u1 = samples / (float) sampleSize;
            float u2 = u1 + 1 / (float) sampleSize;

            addVertex(vertexconsumer, matrix4f,matrix3f, drawFrom, bottomAngleVec, r,g,b,u1, 1F, packedLightIn);
            addVertex(vertexconsumer, matrix4f,matrix3f, sample, bottomAngleVec,  r,g,b,u2,1F, packedLightIn);
            addVertex(vertexconsumer, matrix4f,matrix3f, sample, topAngleVec, r,g,b,u2,0F, packedLightIn);
            addVertex(vertexconsumer, matrix4f,matrix3f, drawFrom, topAngleVec, r,g,b, u1,0F, packedLightIn);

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
}
