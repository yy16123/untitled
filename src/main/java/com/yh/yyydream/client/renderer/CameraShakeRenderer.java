package com.yh.yyydream.client.renderer;

import com.yh.yyydream.util.CameraShake;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;


public class CameraShakeRenderer extends EntityRenderer<CameraShake> {

    public CameraShakeRenderer(EntityRendererProvider.Context context) {
        super(context);
    }


    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull CameraShake entity) {
        return ResourceLocation.fromNamespaceAndPath("yyydream", "textures/empty.png");
    }
}