package com.yh.yyydream.client.model;

import com.yh.yyydream.Yyydream;
import com.yh.yyydream.entity.projectile.DreadstarBombEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class DreadStarBombModel extends GeoModel<DreadstarBombEntity> {
    @Override
    public ResourceLocation getAnimationResource(DreadstarBombEntity entity) {
        return new ResourceLocation(Yyydream.MODID, "animations/projectile/dsbomb.animation.json");
    }

    @Override
    public ResourceLocation getModelResource(DreadstarBombEntity entity) {
        return new ResourceLocation(Yyydream.MODID, "geo/projectile/dsbomb.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(DreadstarBombEntity entity) {
        return new ResourceLocation(Yyydream.MODID,
                "textures/entities/dreadstar/dsbombinner.png");
    }
}
