package com.yh.yyydream.util;

import net.minecraft.client.Minecraft;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.animation.Animation;
import software.bernie.geckolib.core.animation.AnimationController;

public class YyyAnimationController<T extends GeoAnimatable> extends AnimationController<T> {

    public YyyAnimationController(T animatable, String name, int transitionTickTime, AnimationStateHandler<T> animationHandler) {
        super(animatable, name, transitionTickTime, animationHandler);
    }
    @Override
    public boolean tryTriggerAnimation(String animName) {
        forceAnimationReset();
        adjustTick(animatable.getTick(animatable) + Minecraft.getInstance().getPartialTick());
        return super.tryTriggerAnimation(animName);
    }

//    @Override
//    protected double adjustTick(double tick) {
//        if (this.shouldResetTick) {
//            if (getAnimationState() == State.TRANSITIONING) {
//                this.tickOffset = tick;
//            }
//            else if (getAnimationState() != State.STOPPED) {
//                this.tickOffset += transitionLength;
//            }
//            this.shouldResetTick = false;
//        }
//
//        double adjustedTick = this.animationSpeedModifier.apply(this.animatable) * Math.max(tick - this.tickOffset, 0);
//        if (this.currentAnimation != null && this.currentAnimation.loopType() == Animation.LoopType.LOOP) adjustedTick = adjustedTick % this.currentAnimation.animation().length();
//        return adjustedTick;
//    }
}