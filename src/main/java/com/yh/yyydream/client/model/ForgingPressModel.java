package com.yh.yyydream.client.model;

import com.yh.yyydream.Yyydream;
import com.yh.yyydream.entity.Monsters.ForgingPressEntity;
import com.yh.yyydream.entity.projectile.DreadstarBulletEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class ForgingPressModel extends GeoModel<ForgingPressEntity> {
    @Override
    public ResourceLocation getAnimationResource(ForgingPressEntity entity) {
        return new ResourceLocation(Yyydream.MODID, "animations/forging_press.animation.json");
    }

    @Override
    public ResourceLocation getModelResource(ForgingPressEntity entity) {
        return new ResourceLocation(Yyydream.MODID, "geo/forging_press.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(ForgingPressEntity entity) {
        return new ResourceLocation(Yyydream.MODID,
                "textures/entities/forging_press.png");
    }
}
