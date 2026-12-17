package com.yh.yyydream.client.model;

import com.yh.yyydream.Yyydream;
import com.yh.yyydream.entity.projectile.DreadstarMeteorEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class DreadStarMeteorModel extends GeoModel<DreadstarMeteorEntity> {
    @Override
    public ResourceLocation getAnimationResource(DreadstarMeteorEntity entity) {
        return new ResourceLocation(Yyydream.MODID, "animations/projectile/dsmeteor.animation.json");
    }

    @Override
    public ResourceLocation getModelResource(DreadstarMeteorEntity entity) {
        return new ResourceLocation(Yyydream.MODID, "geo/projectile/dsmeteor.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(DreadstarMeteorEntity entity) {
        return new ResourceLocation(Yyydream.MODID,
                "textures/entities/dreadstar/dsmeteor.png");
    }
}
