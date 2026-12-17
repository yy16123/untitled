package com.yh.yyydream.client.model;

import com.yh.yyydream.Yyydream;
import com.yh.yyydream.entity.Monsters.ForgingPressEntity;
import com.yh.yyydream.entity.Monsters.WanderEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class WanderModel extends GeoModel<WanderEntity> {
    @Override
    public ResourceLocation getAnimationResource(WanderEntity entity) {
        return new ResourceLocation(Yyydream.MODID, "animations/wander.animation.json");
    }

    @Override
    public ResourceLocation getModelResource(WanderEntity entity) {
        return new ResourceLocation(Yyydream.MODID, "geo/wander.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(WanderEntity entity) {
        return new ResourceLocation(Yyydream.MODID,
                "textures/entities/wander.png");
    }
}
