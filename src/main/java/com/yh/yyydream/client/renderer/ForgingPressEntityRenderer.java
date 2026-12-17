package com.yh.yyydream.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.yh.yyydream.client.model.ForgingPressModel;
import com.yh.yyydream.entity.Monsters.ForgingPressEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.renderer.GeoEntityRenderer;


public class ForgingPressEntityRenderer extends GeoEntityRenderer<ForgingPressEntity> {
    public ForgingPressEntityRenderer(EntityRendererProvider.Context context) {
        super(context, new ForgingPressModel());
        this.shadowRadius = 1.0F;
    }

    @Override
    public RenderType getRenderType(ForgingPressEntity animatable, ResourceLocation texture, @Nullable MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityCutoutNoCull(texture);
    }

    @Override
    public void render(ForgingPressEntity entity, float entityYaw, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
        super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
    }
}

