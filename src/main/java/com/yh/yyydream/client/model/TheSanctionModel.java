package com.yh.yyydream.client.model;

import com.yh.yyydream.item.The_Sanction;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class TheSanctionModel extends GeoModel<The_Sanction> {
    @Override
    public ResourceLocation getModelResource(The_Sanction animatable) {
        return new ResourceLocation("yyydream", "geo/weapon/the_sanction.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(The_Sanction animatable) {
        return new ResourceLocation("yyydream", "textures/item/weapon/the_sanction.png");
    }

    @Override
    public ResourceLocation getAnimationResource(The_Sanction animatable) {
        return new ResourceLocation("yyydream", "animations/item/the_sanction.animation.json");
    }
}