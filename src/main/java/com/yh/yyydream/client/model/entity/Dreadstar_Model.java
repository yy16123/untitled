package com.yh.yyydream.client.model.entity;

// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.yh.yyydream.client.animation.Dreadstar_Animation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import com.yh.yyydream.entity.Bosses.DreadStarEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public class Dreadstar_Model extends HierarchicalModel<DreadStarEntity> {
    // This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("yyydream", "dreadstar_model"), "main");
    private final ModelPart main;
    private final ModelPart root;//以后上层文件都叫root
    private final ModelPart rightLeg;
    private final ModelPart leftLeg;
    private final ModelPart body2;
    private final ModelPart upperBody;
    private final ModelPart body;
    private final ModelPart wings;
    private final ModelPart rightwing;
    private final ModelPart leftwing;
    private final ModelPart head;
    private final ModelPart leftArm;
    private final ModelPart leftArmBone2;
    private final ModelPart hand3;
    private final ModelPart leftfingers;
    private final ModelPart leftfinger2;
    private final ModelPart leftfinger1;
    private final ModelPart gun;
    private final ModelPart gunqian;
    private final ModelPart rightArm;
    private final ModelPart rightArmBone2;
    private final ModelPart hand4;
    private final ModelPart rightfingers;
    private final ModelPart rightfinger2;
    private final ModelPart rightfinger1;
    private final ModelPart body3;
    private DreadStarEntity entity;


    public Dreadstar_Model(ModelPart root) {
        this.root = root;
        this.main = root.getChild("main");
        this.rightLeg = this.main.getChild("rightLeg");
        this.leftLeg = this.main.getChild("leftLeg");
        this.body2 = this.main.getChild("body2");
        this.upperBody = this.body2.getChild("upperBody");
        this.body = this.upperBody.getChild("body");
        this.wings = this.body.getChild("wings");
        this.rightwing = this.wings.getChild("rightwing");
        this.leftwing = this.wings.getChild("leftwing");
        this.head = this.upperBody.getChild("head");
        this.leftArm = this.upperBody.getChild("leftArm");
        this.leftArmBone2 = this.leftArm.getChild("leftArmBone2");
        this.hand3 = this.leftArmBone2.getChild("hand3");
        this.leftfingers = this.hand3.getChild("leftfingers");
        this.leftfinger2 = this.leftfingers.getChild("leftfinger2");
        this.leftfinger1 = this.leftfingers.getChild("leftfinger1");
        this.gun = this.hand3.getChild("gun");
        this.gunqian = this.gun.getChild("gunqian");
        this.rightArm = this.upperBody.getChild("rightArm");
        this.rightArmBone2 = this.rightArm.getChild("rightArmBone2");
        this.hand4 = this.rightArmBone2.getChild("hand4");
        this.rightfingers = this.hand4.getChild("rightfingers");
        this.rightfinger2 = this.rightfingers.getChild("rightfinger2");
        this.rightfinger1 = this.rightfingers.getChild("rightfinger1");
        this.body3 = this.body2.getChild("body3");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition main = partdefinition.addOrReplaceChild("main", CubeListBuilder.create(), PartPose.offset(0.0F, -38.0F, 0.0F));

        PartDefinition rightLeg = main.addOrReplaceChild("rightLeg", CubeListBuilder.create().texOffs(294, 175).addBox(-9.5F, 0.0F, -9.5F, 19.0F, 36.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offset(-18.5F, 26.0F, -0.5F));

        PartDefinition leftLeg = main.addOrReplaceChild("leftLeg", CubeListBuilder.create().texOffs(202, 300).addBox(-9.5F, 0.0F, -9.5F, 19.0F, 36.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offset(18.5F, 26.0F, -0.5F));

        PartDefinition body2 = main.addOrReplaceChild("body2", CubeListBuilder.create(), PartPose.offset(0.0F, 26.0F, 0.0F));

        PartDefinition upperBody = body2.addOrReplaceChild("upperBody", CubeListBuilder.create(), PartPose.offset(0.0F, -10.0F, 1.0F));

        PartDefinition body = upperBody.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 145).addBox(-29.0F, -27.0F, -18.0F, 58.0F, 27.0F, 29.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-31.0F, -57.0F, -20.0F, 62.0F, 32.0F, 33.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition wings = body.addOrReplaceChild("wings", CubeListBuilder.create(), PartPose.offset(23.5F, -48.0F, 32.0F));

        PartDefinition rightwing = wings.addOrReplaceChild("rightwing", CubeListBuilder.create().texOffs(0, 254).addBox(-9.0F, -16.0F, -2.0F, 9.0F, 32.0F, 38.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-42.5F, -1.0F, -19.0F, 0.2182F, 0.0F, 0.0F));

        PartDefinition leftwing = wings.addOrReplaceChild("leftwing", CubeListBuilder.create().texOffs(228, 230).addBox(0.0F, -16.0F, -2.0F, 9.0F, 32.0F, 38.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.5F, -1.0F, -19.0F, 0.2182F, 0.0F, 0.0F));

        PartDefinition head = upperBody.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 65).addBox(-14.0F, -14.0F, -36.0F, 28.0F, 28.0F, 52.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -54.0F, -12.0F));

        PartDefinition leftArm = upperBody.addOrReplaceChild("leftArm", CubeListBuilder.create().texOffs(174, 175).addBox(-0.25F, -30.0F, -13.5F, 27.0F, 22.0F, 33.0F, new CubeDeformation(0.0F))
                .texOffs(160, 65).addBox(-0.25F, -8.0F, -13.5F, 42.0F, 22.0F, 33.0F, new CubeDeformation(0.0F)), PartPose.offset(31.25F, -42.0F, -6.5F));

        PartDefinition leftArmBone2 = leftArm.addOrReplaceChild("leftArmBone2", CubeListBuilder.create(), PartPose.offsetAndRotation(19.75F, 14.0F, 3.15F, -0.3491F, 0.0F, 0.0F));

        PartDefinition leftArmBone2_r1 = leftArmBone2.addOrReplaceChild("leftArmBone2_r1", CubeListBuilder.create().texOffs(278, 300).addBox(-7.0F, 1.5F, -5.0F, 14.0F, 26.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.1823F, 0.027F, 0.0873F, 0.0F, 0.0F));

        PartDefinition hand3 = leftArmBone2.addOrReplaceChild("hand3", CubeListBuilder.create().texOffs(0, 201).addBox(-14.5F, 0.0459F, -13.4196F, 29.0F, 25.0F, 28.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 18.2177F, 1.827F, 0.3491F, 0.0F, 0.0F));

        PartDefinition leftfingers = hand3.addOrReplaceChild("leftfingers", CubeListBuilder.create(), PartPose.offset(0.0F, 25.0459F, 1.0892F));

        PartDefinition leftfinger2 = leftfingers.addOrReplaceChild("leftfinger2", CubeListBuilder.create(), PartPose.offset(6.5F, 0.0F, -0.5088F));

        PartDefinition leftfinger2_r1 = leftfinger2.addOrReplaceChild("leftfinger2_r1", CubeListBuilder.create().texOffs(310, 36).mirror().addBox(0.0F, -3.0F, -10.0F, 4.0F, 16.0F, 20.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0873F));

        PartDefinition leftfinger2_r2 = leftfinger2.addOrReplaceChild("leftfinger2_r2", CubeListBuilder.create().texOffs(94, 316).addBox(0.0F, -3.0F, -9.95F, 4.0F, 16.0F, 19.875F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, -0.35F, 0.0F, 0.0F, 0.0F, 0.0873F));

        PartDefinition leftfinger1 = leftfingers.addOrReplaceChild("leftfinger1", CubeListBuilder.create(), PartPose.offset(-6.5F, 0.0F, -0.5088F));

        PartDefinition leftfinger1_r1 = leftfinger1.addOrReplaceChild("leftfinger1_r1", CubeListBuilder.create().texOffs(310, 72).mirror().addBox(-4.0F, -3.0F, -10.0F, 4.0F, 16.0F, 20.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.0873F));

        PartDefinition leftfinger1_r2 = leftfinger1.addOrReplaceChild("leftfinger1_r2", CubeListBuilder.create().texOffs(140, 316).addBox(-4.0F, -3.0F, -9.95F, 4.0F, 16.0F, 19.9F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, -0.375F, 0.0F, 0.0F, 0.0F, -0.0873F));

        PartDefinition gun = hand3.addOrReplaceChild("gun", CubeListBuilder.create().texOffs(31, 398).addBox(-9.05F, 0.5F, -8.3044F, 18.0F, 10.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.45F, 24.5459F, -0.1152F));

        PartDefinition gunqian = gun.addOrReplaceChild("gunqian", CubeListBuilder.create().texOffs(47, 482).addBox(51.5F, -56.0F, -5.6088F, 6.0F, 16.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(47, 482).addBox(43.5F, -56.0F, -5.6088F, 6.0F, 16.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(47, 482).addBox(43.5F, -56.0F, 2.3912F, 6.0F, 16.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(47, 482).addBox(51.5F, -56.0F, 2.3912F, 6.0F, 16.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(-50.55F, 66.5F, -0.6956F));

        PartDefinition rightArm = upperBody.addOrReplaceChild("rightArm", CubeListBuilder.create().texOffs(190, 0).addBox(-26.75F, -30.0F, -13.5F, 27.0F, 22.0F, 33.0F, new CubeDeformation(0.0F))
                .texOffs(174, 120).addBox(-41.75F, -8.0F, -13.5F, 42.0F, 22.0F, 33.0F, new CubeDeformation(0.0F)), PartPose.offset(-31.25F, -42.0F, -6.5F));

        PartDefinition rightArmBone2 = rightArm.addOrReplaceChild("rightArmBone2", CubeListBuilder.create(), PartPose.offsetAndRotation(-19.75F, 14.0F, 3.15F, -0.3491F, 0.0F, 0.0F));

        PartDefinition rightArmBone2_r1 = rightArmBone2.addOrReplaceChild("rightArmBone2_r1", CubeListBuilder.create().texOffs(310, 0).addBox(-7.0F, 1.5F, -5.0F, 14.0F, 26.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.1823F, 0.027F, 0.0873F, 0.0F, 0.0F));

        PartDefinition hand4 = rightArmBone2.addOrReplaceChild("hand4", CubeListBuilder.create().texOffs(114, 230).addBox(-14.5F, 0.0459F, -13.4196F, 29.0F, 25.0F, 28.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 18.2177F, 1.827F, 0.3491F, 0.0F, 0.0F));

        PartDefinition rightfingers = hand4.addOrReplaceChild("rightfingers", CubeListBuilder.create(), PartPose.offset(0.0F, 25.0459F, 1.0892F));

        PartDefinition rightfinger2 = rightfingers.addOrReplaceChild("rightfinger2", CubeListBuilder.create(), PartPose.offset(-6.5F, 0.0F, -0.5088F));

        PartDefinition rightfinger2_r1 = rightfinger2.addOrReplaceChild("rightfinger2_r1", CubeListBuilder.create().texOffs(322, 230).addBox(-4.0F, -3.0F, -9.95F, 4.0F, 16.0F, 19.875F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, -0.35F, 0.0F, 0.0F, 0.0F, -0.0873F));

        PartDefinition rightfinger2_r2 = rightfinger2.addOrReplaceChild("rightfinger2_r2", CubeListBuilder.create().texOffs(310, 36).addBox(-4.0F, -3.0F, -10.0F, 4.0F, 16.0F, 20.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.0873F));

        PartDefinition rightfinger1 = rightfingers.addOrReplaceChild("rightfinger1", CubeListBuilder.create(), PartPose.offset(6.5F, 0.0F, -0.5088F));

        PartDefinition rightfinger1_r1 = rightfinger1.addOrReplaceChild("rightfinger1_r1", CubeListBuilder.create().texOffs(322, 265).addBox(0.0F, -3.0F, -9.95F, 4.0F, 16.0F, 19.9F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, -0.375F, 0.0F, 0.0F, 0.0F, 0.0873F));

        PartDefinition rightfinger1_r2 = rightfinger1.addOrReplaceChild("rightfinger1_r2", CubeListBuilder.create().texOffs(310, 72).addBox(0.0F, -3.0F, -10.0F, 4.0F, 16.0F, 20.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0873F));

        PartDefinition body3 = body2.addOrReplaceChild("body3", CubeListBuilder.create().texOffs(94, 283).addBox(-16.0F, -4.0F, -12.0F, 32.0F, 11.0F, 22.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -6.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 512, 512);
    }

    @Override
    public void setupAnim(DreadStarEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        this.entity = entity;
        this.animateHeadLookTarget(netHeadYaw, headPitch);
        boolean awakeStarted = entity.getAnimationState("awaken").isStarted();
        if (!entity.getIsAwaken() || !awakeStarted) {
            if(entity.deactivateProgress > 0) {
                this.applyStatic(Dreadstar_Animation.sleep);
            }
        }
        if (entity.getIsAwaken()) {
            this.animateWalk(Dreadstar_Animation.walk, limbSwing, limbSwingAmount, 1.2F, 1.2F);//可以加个attackstate=0时才可触发来确保不会动作冲突
        }
        this.animate(entity.getAnimationState("idle"),           Dreadstar_Animation.idle,          ageInTicks, 1.0F);
        this.animate(entity.getAnimationState("awaken"),         Dreadstar_Animation.awaken,       ageInTicks, 1.0F);
        this.animate(entity.getAnimationState("attackright"),    Dreadstar_Animation.attackright,  ageInTicks, 1.0F);
        this.animate(entity.getAnimationState("attackleft"),     Dreadstar_Animation.attackleft,   ageInTicks, 1.0F);
        this.animate(entity.getAnimationState("attack2right"), Dreadstar_Animation.attack2right, ageInTicks, 1.0F);
        this.animate(entity.getAnimationState("attack2left"),  Dreadstar_Animation.attack2left,  ageInTicks, 1.0F);
        this.animate(entity.getAnimationState("earthquake"),     Dreadstar_Animation.earthquake,   ageInTicks, 1.0F);
        this.animate(entity.getAnimationState("beatbegin"),      Dreadstar_Animation.beatbegin,    ageInTicks, 1.0F);
        this.animate(entity.getAnimationState("headbeam"),       Dreadstar_Animation.headbeam,     ageInTicks, 1.0F);
        this.animate(entity.getAnimationState("shoot"),          Dreadstar_Animation.shoot,         ageInTicks, 1.0F);
        this.animate(entity.getAnimationState("bomb"),           Dreadstar_Animation.bomb,          ageInTicks, 1.0F);
        this.animate(entity.getAnimationState("foot"),           Dreadstar_Animation.foot,          ageInTicks, 1.0F);
        this.animate(entity.getAnimationState("doubleswing"),    Dreadstar_Animation.doubleswing,   ageInTicks, 1.0F);
        this.animate(entity.getAnimationState("beatloop"),        Dreadstar_Animation.beatloop,       ageInTicks, 1.0F);
        this.animate(entity.getAnimationState("beatfail"),       Dreadstar_Animation.beatfail,      ageInTicks, 1.0F);
        this.animate(entity.getAnimationState("beatsuccess"),     Dreadstar_Animation.beatsuccess,   ageInTicks, 1.0F);
        this.animate(entity.getAnimationState("punch"),           Dreadstar_Animation.punch,         ageInTicks, 1.0F);
        this.animate(entity.getAnimationState("jump"),           Dreadstar_Animation.jump,           ageInTicks, 1.0F);
        this.animate(entity.getAnimationState("phase"),          Dreadstar_Animation.phase,          ageInTicks, 1.0F);
        this.animate(entity.getAnimationState("death"),           Dreadstar_Animation.death,         ageInTicks, 1.0F);
    }
    private void animateHeadLookTarget(float yRot, float xRot) {
        this.head.xRot = xRot * ((float) Math.PI / 180F);
        this.head.yRot = yRot * ((float) Math.PI / 180F);
    }
    public Vec3 getHeadAnchor(Vec3 offsetIn) {
        PoseStack stack = new PoseStack();
        stack.pushPose();
        this.root.translateAndRotate(stack);
        this.main.translateAndRotate(stack);
        this.body2.translateAndRotate(stack);
        this.upperBody.translateAndRotate(stack);
        this.head.translateAndRotate(stack);
        Vector4f anchor = new Vector4f(
                (float) offsetIn.x, (float) offsetIn.y, (float) offsetIn.z, 1.0F);
        anchor.mul(stack.last().pose());
        Vec3 result = new Vec3(-anchor.x(), -anchor.y(), anchor.z());
        stack.popPose();
        return result.add(0, 1.3D, 0);
    }
    public void translateToHand(PoseStack matrixStack) {
        this.root.translateAndRotate(matrixStack);
        this.main.translateAndRotate(matrixStack);
        this.body2.translateAndRotate(matrixStack);
        this.upperBody.translateAndRotate(matrixStack);
        this.leftArm.translateAndRotate(matrixStack);
        this.leftArmBone2.translateAndRotate(matrixStack);
        this.hand3.translateAndRotate(matrixStack);
        this.leftfingers.translateAndRotate(matrixStack);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        float partialTick = Minecraft.getInstance().getPartialTick();
        float fade = this.entity == null ? 1.0F : (this.entity.getIsAwaken() && this.entity.deactivateProgress <= 0 ? 1.0F : this.entity.getAwakenFade(partialTick));
        float tint = Mth.clamp(Mth.lerp(fade, 0.4F, 1.0F), 0.0F, 1.0F);
        main.render(poseStack, vertexConsumer, packedLight, packedOverlay, tint, tint, tint, alpha);
    }
    // only for glow texture
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float strength) {
        this.main.render(poseStack, vertexConsumer, packedLight, packedOverlay, strength, strength, strength, 1.0F);
    }

    @Override
    public ModelPart root() {
        return this.root;
    }

}