package com.yh.yyydream.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.yh.yyydream.Yyydream;
import com.yh.yyydream.client.model.entity.Forging_Press_Model;
import com.yh.yyydream.entity.Monsters.ForgingPressEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class Forging_Press_Renderer extends MobRenderer<ForgingPressEntity, Forging_Press_Model> {
    private static final ResourceLocation TEXTURE = new ResourceLocation(Yyydream.MODID, "textures/entities/forging_press.png");
    private static final ResourceLocation GLOW_TEXTURE = new ResourceLocation(Yyydream.MODID, "textures/entities/forging_press_glow.png");

    public Forging_Press_Renderer(EntityRendererProvider.Context context) {
        super(context, new Forging_Press_Model(context.bakeLayer(Forging_Press_Model.LAYER_LOCATION)), 1.0F);
        this.addLayer(new Forging_Press_Renderer.GlowLayer(this));
    }

    @Override
    public ResourceLocation getTextureLocation(ForgingPressEntity entity) {
        return TEXTURE;
    }

    @Override
    protected float getFlipDegrees(ForgingPressEntity entity) {
        return 0.0F;
    }
    static class GlowLayer extends RenderLayer<ForgingPressEntity, Forging_Press_Model> {
        public GlowLayer(Forging_Press_Renderer renderer) {
            super(renderer);
        }

        @Override
        public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight, ForgingPressEntity entity,
                           float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks,
                           float netHeadYaw, float headPitch) {
            VertexConsumer consumer = buffer.getBuffer(RenderType.eyes(GLOW_TEXTURE));
            this.getParentModel().renderToBuffer(poseStack, consumer, 240, OverlayTexture.NO_OVERLAY, 1.0F, 1,1,1);
        }
    }
}
