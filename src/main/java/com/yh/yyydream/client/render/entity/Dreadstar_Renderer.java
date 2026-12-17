package com.yh.yyydream.client.render.entity;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yh.yyydream.Yyydream;
import com.yh.yyydream.client.model.entity.Dreadstar_Model;
import com.yh.yyydream.client.render.layer.DreadstarRiderLayer;
import com.yh.yyydream.client.renderer.YdRenderTypes;
import com.yh.yyydream.entity.Bosses.DreadStarEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.joml.Matrix3f;
import org.joml.Matrix4f;

@OnlyIn(Dist.CLIENT)
public class Dreadstar_Renderer extends MobRenderer<DreadStarEntity,Dreadstar_Model> {

    private static final ResourceLocation TEXTURE = new ResourceLocation(Yyydream.MODID, "textures/entities/dreadstar/meteorite.png");
    private static final ResourceLocation TEXTURE_SHOOT = new ResourceLocation(Yyydream.MODID, "textures/entities/dreadstar/dreadstarshoot.png");
    private static final ResourceLocation TEXTURE_SLEEP = new ResourceLocation(Yyydream.MODID, "textures/entities/dreadstar/meteoritesleep.png");
    private static final ResourceLocation BEAM_TEXTURE = new ResourceLocation(Yyydream.MODID, "textures/entities/dreadstar/dreadstarbeam.png");
    private static final ResourceLocation BEAM_END_TEXTURE = new ResourceLocation(Yyydream.MODID, "textures/entities/dreadstar/dreadstarbeam_end.png");
    private static final ResourceLocation BEAM_OUTER_TEXTURE = new ResourceLocation(Yyydream.MODID, "textures/entities/dreadstar/dreadstarbeam_outer.png");

    public Dreadstar_Renderer(EntityRendererProvider.Context renderManagerIn) {
        super(renderManagerIn, new Dreadstar_Model(renderManagerIn.bakeLayer(Dreadstar_Model.LAYER_LOCATION)), 2.0F);
        this.addLayer(new DreadStarGlowLayer(this));
        this.addLayer(new DreadstarRiderLayer(this));
    }

    @Override
    public ResourceLocation getTextureLocation(DreadStarEntity entity) {
        float p = entity.deactivateProgress;
        if (p <= 35.0F) {
            return entity.getAttackState() == 6 ? TEXTURE_SHOOT : TEXTURE;
        }
        return TEXTURE_SLEEP;
    }

    @Override
    protected void scale(DreadStarEntity entitylivingbaseIn, PoseStack matrixStackIn, float partialTickTime) {
        matrixStackIn.scale(1F, 1F, 1F);
    }

    @Override
    protected float getFlipDegrees(DreadStarEntity entity) {
        return 0;
    }

    static class DreadStarGlowLayer extends RenderLayer<DreadStarEntity, Dreadstar_Model> {

        private static final ResourceLocation GLOW_TEXTURE = new ResourceLocation(Yyydream.MODID, "textures/entities/dreadstar/glowdreadstar.png");

        public DreadStarGlowLayer(Dreadstar_Renderer renderer) {
            super(renderer);
        }

        @Override
        public void render(PoseStack pose, MultiBufferSource buffer, int packedLight, DreadStarEntity entity,
                           float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks,
                           float netHeadYaw, float headPitch) {
            // 旧逻辑：progress>=10 或死亡(100) 跳过发光
            if (entity.deactivateProgress >= 10.0F || entity.getAttackState() == 100) {
                return;
            }
            float strength;
            if (entity.isFiring()) {
                strength = 1.0F;
            } else {
                float pulse = (float) (Math.sin(ageInTicks * 0.08F) * 0.5 + 0.5);
                strength = (0.2F + pulse * 0.8F) * 0.8F;
            }
            VertexConsumer consumer = buffer.getBuffer(RenderType.eyes(GLOW_TEXTURE));
            this.getParentModel().renderToBuffer(pose, consumer, 240, OverlayTexture.NO_OVERLAY, strength);
        }
    }
    @Override
    public void render(DreadStarEntity entity, float entityYaw, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
        super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
        if (entity.level().isClientSide() && entity.getAttackState() == 5 && entity.isFiring()) {
            Vec3 endWorld = entity.getBeamEndPosition();
            if (endWorld == null) return;
            float bodyYaw = Mth.rotLerp(partialTick, entity.yBodyRotO, entity.yBodyRot);
            Vec3 startWorld = entity.getPosition(partialTick)
                    .add(this.model.getHeadAnchor(new Vec3(0.0F, -0.11F, -2.03F))
                            .yRot((float) (Math.PI - bodyYaw * ((float) Math.PI / 180F))));
            // 转换为相对坐标
            Vec3 startRel = startWorld.subtract(entity.getPosition(partialTick));
            Vec3 endRel = endWorld.subtract(entity.getPosition(partialTick));
            Vec3 direction = endRel.subtract(startRel);
            float length = (float) direction.length();
            if (length < 0.1F) return;
            direction = direction.normalize();

            float yaw = (float) Math.atan2(direction.x, direction.z);
            float pitch = (float) -Math.asin(direction.y);

            float ageInTicks = entity.tickCount + partialTick;
            float shakeX = (float) Math.sin(ageInTicks * 4F) * 0.060F;
            float shakeY = (float) Math.sin(ageInTicks * 4F + 1.2F) * 0.060F;
            float shakeZ = (float) Math.sin(ageInTicks * 4F + 2.4F) * 0.060F;
            poseStack.pushPose();
            poseStack.translate(startRel.x + shakeX, startRel.y +shakeY, startRel.z +shakeZ);
            poseStack.mulPose(Axis.YP.rotation(yaw));
            poseStack.mulPose(Axis.XP.rotation(pitch));

            renderLaser(entity, poseStack, bufferSource, partialTick, startRel, endRel);
            renderOuterLaser(entity, poseStack, bufferSource, partialTick, startRel, endRel);
            poseStack.popPose();
        }
    }
    private void renderLaser(DreadStarEntity entity, PoseStack poseStack, MultiBufferSource bufferSource,
                             float partialTick, Vec3 start, Vec3 end) {
        Vec3 direction = end.subtract(start);
        float length = (float) direction.length();
        if (length < 0.1F) return;

        VertexConsumer consumer = bufferSource.getBuffer(YdRenderTypes.getEnergyBeam(BEAM_TEXTURE));
        PoseStack.Pose pose = poseStack.last();
        Matrix4f mat4 = pose.pose();
        Matrix3f mat3 = pose.normal();

        // 矩形尺寸：宽度 (X轴方向) 和 高度 (Y轴方向)
        float beamWidth = 0.7F;   // X轴宽度
        float beamHeight = 0.7F;  // Y轴高度（可改为不同值实现扁平效果）

        float speed = 0.5F;
        float vStart = ((float) entity.tickCount + partialTick) * -0.25F * speed;
        float vEnd = vStart + length * 0.15F;
        float startAlpha = 1.0F;
        float endAlpha = 1.0F;

        float[][] corners = {
                {-beamWidth, -beamHeight},
                {-beamWidth,  beamHeight},
                { beamWidth,  beamHeight},
                { beamWidth, -beamHeight}
        };
        int vertices = 4;  // 四个角点
        float f4 = corners[0][0];
        float f5 = corners[0][1];
        float f6 = 0.0F;

        for (int j = 0; j <= vertices; ++j) {
            int idx = j % vertices;
            float x = corners[idx][0];
            float y = corners[idx][1];
            float u = (float) idx + 1;

            // 近端（Z=0）
            consumer.vertex(mat4, f4 * 0.7F, f5 * 0.7F, 0.0F)
                    .color(1,1,1,startAlpha)
                    .uv(0.0F, vStart)
                    .overlayCoords(0,10)
                    .uv2(240)
                    .normal(mat3,0,-1,0)
                    .endVertex();

            consumer.vertex(mat4, f4, f5, length)
                    .color(1,1,1,endAlpha)
                    .uv(0.0F, vEnd)
                    .overlayCoords(0,10)
                    .uv2(240)
                    .normal(mat3,0,-1,0)
                    .endVertex();

            consumer.vertex(mat4, x, y, length)
                    .color(1,1,1,endAlpha)
                    .uv(1.0F, vEnd)
                    .overlayCoords(0,10)
                    .uv2(240)
                    .normal(mat3,0,-1,0)
                    .endVertex();

            consumer.vertex(mat4, x * 0.7F, y * 0.7F, 0.0F)
                    .color(1,1,1,startAlpha)
                    .uv(1.0F, vStart)
                    .overlayCoords(0,10)
                    .uv2(240)
                    .normal(mat3,0,-1,0)
                    .endVertex();

            f4 = x;
            f5 = y;
        }
        VertexConsumer endConsumer = bufferSource.getBuffer(YdRenderTypes.getEnergyBeamEnd(BEAM_END_TEXTURE));
        float zEnd = length;
        float u0 = 0, v0 = 0, u1 = 1, v1 = 1;
        int[] indices = {0,1,2, 0,2,3};
        for (int i = 0; i < indices.length; i++) {
            int idx = indices[i];
            float x = corners[idx][0];
            float y = corners[idx][1];
            float u = (idx == 0 || idx == 3) ? u0 : u1;
            float v = (idx == 0 || idx == 1) ? v0 : v1;
            endConsumer.vertex(mat4, x, y, zEnd)
                    .color(1,1,1,1F)
                    .uv(u, v)
                    .overlayCoords(0,10)
                    .uv2(240)
                    .normal(mat3, 0, 0, 1)
                    .endVertex();
        }
    }
    private void renderOuterLaser(DreadStarEntity entity, PoseStack poseStack, MultiBufferSource bufferSource,
                                  float partialTick, Vec3 start, Vec3 end) {
        Vec3 direction = end.subtract(start);
        float length = (float) direction.length();
        if (length < 0.1F) return;

        VertexConsumer consumer = bufferSource.getBuffer(YdRenderTypes.getEnergyBeam(BEAM_OUTER_TEXTURE));
        PoseStack.Pose pose = poseStack.last();
        Matrix4f mat4 = pose.pose();
        Matrix3f mat3 = pose.normal();

        float beamWidth = 1.0F;
        float beamHeight = 1.0F;

        float speed = 1.0F;
        float vStart = ((float) entity.tickCount + partialTick) * -0.25F * speed;
        float vEnd = vStart + length * 0.15F;
        float startAlpha = 1.0F;
        float endAlpha = 0.0F;

        int sides = 8;
        float[] xs = new float[sides];
        float[] ys = new float[sides];
        double angleStep = 2 * Math.PI / sides;
        for (int i = 0; i < sides; i++) {
            double angle = i * angleStep;
            xs[i] = (float) Math.cos(angle) * beamWidth;
            ys[i] = (float) Math.sin(angle) * beamHeight;
        }

        float f4 = xs[0];
        float f5 = ys[0];
        for (int j = 0; j <= sides; ++j) {
            int idx = j % sides;
            float x = xs[idx];
            float y = ys[idx];
            float u = (float) idx / sides;  // UV 沿圆周

            consumer.vertex(mat4, f4 * 0.7F, f5 * 0.7F, 0.0F)
                    .color(1,1,1,startAlpha)
                    .uv(u, vStart)
                    .overlayCoords(0,10)
                    .uv2(240)
                    .normal(mat3,0,-1,0)
                    .endVertex();

            // 远端（Z=length）
            consumer.vertex(mat4, f4, f5, length)
                    .color(1,1,1,endAlpha)
                    .uv(u, vEnd)
                    .overlayCoords(0,10)
                    .uv2(240)
                    .normal(mat3,0,-1,0)
                    .endVertex();

            consumer.vertex(mat4, x, y, length)
                    .color(1,1,1,endAlpha)
                    .uv(u + 1.0F/sides, vEnd)
                    .overlayCoords(0,10)
                    .uv2(240)
                    .normal(mat3,0,-1,0)
                    .endVertex();

            consumer.vertex(mat4, x * 0.7F, y * 0.7F, 0.0F)
                    .color(1,1,1,startAlpha)
                    .uv(u + 1.0F/sides, vStart)
                    .overlayCoords(0,10)
                    .uv2(240)
                    .normal(mat3,0,-1,0)
                    .endVertex();

            f4 = x;
            f5 = y;
        }
    }
    @Override
    public boolean shouldRender(DreadStarEntity entity, Frustum camera, double x, double y, double z) {
        if (super.shouldRender(entity, camera, x, y, z)) {
            return true;
        }
        if (entity.isFiring() && entity.getAttackState() == 5) {
            Vec3 start = entity.getBeamShootFrom(1.0F);
            Vec3 end = entity.getBeamEndPosition();
            if (start != null && end != null) {
                AABB beamBox = new AABB(start, end).inflate(1.0);
                return camera.isVisible(beamBox);
            }
        }
        return false;
    }
}