package com.yh.yyydream.client.model;

import com.yh.yyydream.item.The_Arbiter;
import com.yh.yyydream.item.The_Sanction;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class TheArbiterModel extends GeoModel<The_Arbiter> {
    @Override
    public ResourceLocation getModelResource(The_Arbiter animatable) {
        return new ResourceLocation("yyydream", "geo/weapon/the_arbiter.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(The_Arbiter animatable) {
        return new ResourceLocation("yyydream", "textures/item/weapon/the_arbiter.png");
    }

    @Override
    public ResourceLocation getAnimationResource(The_Arbiter animatable) {
        return new ResourceLocation("yyydream", "animations/item/the_sanction.animation.json");
    }
}