package com.yh.yyydream.client.render.layer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.yh.yyydream.Yyydream;
import com.yh.yyydream.client.model.entity.Dreadstar_Model;
import com.yh.yyydream.client.render.entity.Dreadstar_Renderer;
import com.yh.yyydream.entity.Bosses.DreadStarEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix3f;
import org.joml.Matrix4f;

public class DreadstarRiderLayer extends RenderLayer<DreadStarEntity, Dreadstar_Model> {

    public DreadstarRiderLayer(Dreadstar_Renderer renderer) {
        super(renderer);
    }

    @Override
    public void render(PoseStack pose, MultiBufferSource buffer, int packedLight, DreadStarEntity entity,
                       float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks,
                       float netHeadYaw, float headPitch) {
        if (entity.isVehicle()) {
            float bodyYaw = Mth.rotLerp(partialTick, entity.yBodyRotO, entity.yBodyRot);
            for (Entity passenger : entity.getPassengers()) {
                if (passenger == Minecraft.getInstance().player
                        && Minecraft.getInstance().options.getCameraType().isFirstPerson()) {
                    continue;
                }
                Yyydream.PROXY.releaseRenderingEntity(passenger.getUUID());

                pose.pushPose();
                this.getParentModel().translateToHand(pose);
                pose.translate(0.0F, 0.7F, 1.25F);
                pose.mulPose(Axis.XN.rotationDegrees(90F));
                pose.mulPose(Axis.YN.rotationDegrees(0F));
                renderPassenger(passenger, pose, buffer, packedLight);
                pose.popPose();

                Yyydream.PROXY.blockRenderingEntity(passenger.getUUID());
            }
        }
    }

    private static void renderPassenger(Entity passenger, PoseStack pose, MultiBufferSource buffer, int packedLight) {
        EntityRenderDispatcher dispatcher = Minecraft.getInstance().getEntityRenderDispatcher();
        EntityRenderer<? super Entity> renderer = dispatcher.getRenderer(passenger);
        if (renderer != null) {
            renderer.render(passenger, 0.0F, 0.0F, pose, buffer, packedLight);
        }
    }
}
