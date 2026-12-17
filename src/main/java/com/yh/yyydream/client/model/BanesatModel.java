package com.yh.yyydream.client.model;

import com.yh.yyydream.Yyydream;
import com.yh.yyydream.entity.Bosses.DreadStarEntity;
import com.yh.yyydream.entity.Monsters.BanesatEntity;
import com.yh.yyydream.entity.Monsters.ForgingPressEntity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.model.data.EntityModelData;

public class BanesatModel extends GeoModel<BanesatEntity> {
    @Override
    public void setCustomAnimations(BanesatEntity animatable, long instanceId, AnimationState<BanesatEntity> animationState) {
        CoreGeoBone head = this.getAnimationProcessor().getBone("head");
        EntityModelData extraData = (EntityModelData) animationState.getExtraData().get(DataTickets.ENTITY_MODEL_DATA);
        int attackState = animatable.getAttackState();
        float yawLimit, pitchLimit;
        if (attackState != 5) {
            yawLimit = 35;
            pitchLimit = 30;
        } else {
            yawLimit = 15;
            pitchLimit = 30;
        }
        if(animatable.getAttackState() >= 0) {
            float rotX = Mth.clamp(extraData.headPitch(),-pitchLimit, pitchLimit) * -0.017453292F;
            float rotY = Mth.clamp(extraData.netHeadYaw(),-yawLimit, yawLimit) * 0.017453292F;

            head.setRotX(rotX);
            head.setRotY(rotY);
        }
    }
    @Override
    public ResourceLocation getAnimationResource(BanesatEntity entity) {
        return new ResourceLocation(Yyydream.MODID, "animations/banesat.animation.json");
    }

    @Override
    public ResourceLocation getModelResource(BanesatEntity entity) {
        return new ResourceLocation(Yyydream.MODID, "geo/banesat.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(BanesatEntity entity) {
        return new ResourceLocation(Yyydream.MODID,
                "textures/entities/banesat.png");
    }
}
