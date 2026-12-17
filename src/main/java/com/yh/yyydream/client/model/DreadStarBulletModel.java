package com.yh.yyydream.client.model;

import com.yh.yyydream.Yyydream;
import com.yh.yyydream.entity.projectile.DreadstarBulletEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class DreadStarBulletModel extends GeoModel<DreadstarBulletEntity> {
    @Override
    public ResourceLocation getAnimationResource(DreadstarBulletEntity entity) {
        return new ResourceLocation(Yyydream.MODID, "animations/projectile/dsbullet.animation.json");
    }

    @Override
    public ResourceLocation getModelResource(DreadstarBulletEntity entity) {
        return new ResourceLocation(Yyydream.MODID, "geo/projectile/dsbullet.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(DreadstarBulletEntity entity) {
        return new ResourceLocation(Yyydream.MODID,
                "textures/entities/dreadstar/dsbullet.png");
    }
}
