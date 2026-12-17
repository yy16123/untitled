package com.yh.yyydream.util;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector4f;
import software.bernie.geckolib.cache.object.GeoBone;
import com.mojang.datafixers.util.Pair;

public class MathHelper extends Mth {
//    角度转弧度
    public static float modelDegrees(float degree){
        return (float) ((degree * Math.PI)/180.0F);
    }
//    绕 XYZ 轴的旋转角度转换为四元数（让游戏知道怎么转
    public static Quaternionf quatFromRotationXYZ(float x, float y, float z, boolean degrees) {
        if (degrees) {
            x *= ((float)Math.PI / 180F);
            y *= ((float)Math.PI / 180F);
            z *= ((float)Math.PI / 180F);
        }
        return (new Quaternionf()).rotationXYZ(x, y, z);
    }
    /**
     * 计算基于当前tick和总持续时间的进度因子
     *
     * @param tick      游戏刻
     * @param duration  总持续时间
     * @param inversion 是否反转进度因子计算
     * @return 进度因子 范围0~1之间
     */
    public static float getTickFactor(float tick, float duration, boolean inversion) {
        float v = clamp(tick / duration, 0F, 1F);
        return inversion ? 1F - v : v;
    }
    //用于geckolib到普通实体的旋转
    public static Pair<Vector3f, PoseStack> getModelPosFromModel(PoseStack matrixStack, GeoBone geoBone) {
        Vector3f vector3f = new Vector3f();
        matrixStackFromModel(vector3f,matrixStack, geoBone);
        return new Pair<>(vector3f,matrixStack);
    }
    public static void matrixStackFromModel(Vector3f vector3f,PoseStack matrixStack, GeoBone geoBone) {
        GeoBone parent = geoBone.getParent();
        if (parent != null) matrixStackFromModel(vector3f,matrixStack, parent);
        translateRotateGeckolib(vector3f,geoBone, matrixStack);
    }
    public static void translateRotateGeckolib(Vector3f vector3f,GeoBone bone, PoseStack matrixStackIn) {
        GeoBone parent = bone.getParent();
        if(parent != null) {
            matrixStackIn.translate((double) ((-(bone.getPivotX() - parent.getPivotX()) - bone.getPosX()) / 16.0F),
                    (double) ((-(bone.getPivotY() - parent.getPivotY()) - bone.getPosY() )/ 16.0F),
                    (double) ((bone.getPivotZ() - parent.getPivotZ() + bone.getPosZ()) / 16.0F));
        }
        else {
            matrixStackIn.translate((double) (-(bone.getPivotX() - bone.getPosX()) / 16.0F),
                    (double) (-(bone.getPivotY() + bone.getPosY()) / 16.0F),
                    (double) ((bone.getPivotZ() + bone.getPosZ()) / 16.0F));
        }
        if (bone.getRotZ() != 0.0F) {
            matrixStackIn.mulPose(Axis.ZP.rotation(bone.getRotZ()));
        }
        if (bone.getRotY() != 0.0F) {
            matrixStackIn.mulPose(Axis.YP.rotation(-bone.getRotY()));
        }
        if (bone.getRotX() != 0.0F) {
            matrixStackIn.mulPose(Axis.XP.rotation(-bone.getRotX()));
        }
        vector3f.add(bone.getRotX(),bone.getRotY(),bone.getRotZ());
    }
    //geo坐标转世界坐标
    public static Vec3 getWorldPosFromModel(Entity entity, float entityYaw, GeoBone geoBone) {
        PoseStack matrixStack = new PoseStack();
        matrixStack.translate(entity.getX(), entity.getY(), entity.getZ());
        matrixStack.mulPose(MathHelper.quatFromRotationXYZ(0,   -entityYaw - 180, 180, true));
        matrixStack.scale(-1, -1, 1);
        matrixStack.translate(0, -1.5f, 0);
        MathHelper.matrixStackFromModel(matrixStack, geoBone);
        PoseStack.Pose matrixEntry = matrixStack.last();
        Matrix4f matrix4f = matrixEntry.pose();

        Vector4f vec = new Vector4f(0, 0, 0, 1);
        vec.mul(matrix4f);
        return new Vec3(vec.x(), vec.y()+1.5, vec.z());
    }
    public static void matrixStackFromModel(PoseStack matrixStack, GeoBone geoBone) {
        GeoBone parent = geoBone.getParent();
        if (parent != null) matrixStackFromModel(matrixStack, parent);
        translateRotateGeckolib(geoBone, matrixStack);
    }
    public static void translateRotateGeckolib(GeoBone bone, PoseStack matrixStackIn) {
        GeoBone parent = bone.getParent();
        if(parent != null) {
            matrixStackIn.translate((double) ((bone.getPivotX() - parent.getPivotX() - bone.getPosX()) / 16.0F),
                    (double) ((bone.getPivotY() - parent.getPivotY() + bone.getPosY()) / 16.0F),
                    (double) ((bone.getPivotZ() - parent.getPivotZ() + bone.getPosZ()) / 16.0F));
        }
        else {
            matrixStackIn.translate((double) ((bone.getPivotX() - bone.getPosX()) / 16.0F),
                    (double) ((bone.getPivotY() + bone.getPosY()) / 16.0F),
                    (double) ((bone.getPivotZ() + bone.getPosZ()) / 16.0F));
        }

        if (bone.getRotZ() != 0.0F) {
            matrixStackIn.mulPose(Axis.ZP.rotation(bone.getRotZ()));
        }

        if (bone.getRotY() != 0.0F) {
            matrixStackIn.mulPose(Axis.YP.rotation(bone.getRotY()));
        }

        if (bone.getRotX() != 0.0F) {
            matrixStackIn.mulPose(Axis.XP.rotation(bone.getRotX()));
        }

        matrixStackIn.scale(bone.getScaleX(), bone.getScaleY(), bone.getScaleZ());
    }
    //完
}