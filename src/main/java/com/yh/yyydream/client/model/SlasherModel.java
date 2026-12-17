package com.yh.yyydream.client.model;

import com.yh.yyydream.Yyydream;
import com.yh.yyydream.entity.Monsters.SlasherEntity;
import com.yh.yyydream.entity.Monsters.WanderEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class SlasherModel extends GeoModel<SlasherEntity> {
    @Override
    public ResourceLocation getAnimationResource(SlasherEntity entity) {
        return new ResourceLocation(Yyydream.MODID, "animations/slasher.animation.json");
    }

    @Override
    public ResourceLocation getModelResource(SlasherEntity entity) {
        return new ResourceLocation(Yyydream.MODID, "geo/slasher.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(SlasherEntity entity) {
        return new ResourceLocation(Yyydream.MODID,
                "textures/entities/slasher.png");
    }
}
