package com.yh.yyydream.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.yh.yyydream.Yyydream;
import com.yh.yyydream.client.model.entity.Slasher_Model;
import com.yh.yyydream.client.renderer.YdRenderTypes;
import com.yh.yyydream.entity.Monsters.SlasherEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class Slasher_Renderer extends MobRenderer<SlasherEntity, Slasher_Model> {
    private static final ResourceLocation TEXTURE = new ResourceLocation(Yyydream.MODID, "textures/entities/slasher.png");
    private static final ResourceLocation GLOW_TEXTURE = new ResourceLocation(Yyydream.MODID, "textures/entities/slasher_glow.png");

    public Slasher_Renderer(EntityRendererProvider.Context context) {
        super(context, new Slasher_Model(context.bakeLayer(Slasher_Model.LAYER_LOCATION)), 1.0F);
        this.addLayer(new SlasherGlowLayer(this));
    }

    @Override
    public ResourceLocation getTextureLocation(SlasherEntity entity) {
        return TEXTURE;
    }

    @Override
    protected float getFlipDegrees(SlasherEntity entity) {
        return 0.0F;
    }

    static class SlasherGlowLayer extends RenderLayer<SlasherEntity, Slasher_Model> {
        public SlasherGlowLayer(Slasher_Renderer renderer) {
            super(renderer);
        }

        @Override
        public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight, SlasherEntity entity,
                           float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks,
                           float netHeadYaw, float headPitch) {
            VertexConsumer consumer = buffer.getBuffer(YdRenderTypes.YDEyes(GLOW_TEXTURE));
            this.getParentModel().renderToBuffer(poseStack, consumer, 240, OverlayTexture.NO_OVERLAY, 1.0F, 1,1,1);
        }
    }
}