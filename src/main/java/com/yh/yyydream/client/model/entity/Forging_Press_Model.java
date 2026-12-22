package com.yh.yyydream.client.model.entity;// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.yh.yyydream.client.animation.Forging_Press_Animation;
import com.yh.yyydream.client.animation.Slasher_Animation;
import com.yh.yyydream.entity.Monsters.ForgingPressEntity;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;

public class Forging_Press_Model extends HierarchicalModel<ForgingPressEntity> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("yyydream", "forging_press_model"), "main");
	private final ModelPart main;
	private final ModelPart root;
	private final ModelPart foot;
	private final ModelPart rightfoot;
	private final ModelPart leftfoot;
	private final ModelPart body;
	private final ModelPart body1;
	private final ModelPart head;
	private final ModelPart body2;
	private final ModelPart arm;
	private final ModelPart leftarm;
	private final ModelPart leftzhong;
	private final ModelPart leftxiao;
	private final ModelPart drill;
	private final ModelPart rightarm;
	private final ModelPart rightzhong;
	private final ModelPart rightxiao;
	private final ModelPart crawl;
	private final ModelPart rightc;
	private final ModelPart leftc;

	public Forging_Press_Model(ModelPart root) {
		this.root = root;
		this.main = root.getChild("main");
		this.foot = this.main.getChild("foot");
		this.rightfoot = this.foot.getChild("rightfoot");
		this.leftfoot = this.foot.getChild("leftfoot");
		this.body = this.main.getChild("body");
		this.body1 = this.body.getChild("body1");
		this.head = this.body1.getChild("head");
		this.body2 = this.body.getChild("body2");
		this.arm = this.body.getChild("arm");
		this.leftarm = this.arm.getChild("leftarm");
		this.leftzhong = this.leftarm.getChild("leftzhong");
		this.leftxiao = this.leftzhong.getChild("leftxiao");
		this.drill = this.leftxiao.getChild("drill");
		this.rightarm = this.arm.getChild("rightarm");
		this.rightzhong = this.rightarm.getChild("rightzhong");
		this.rightxiao = this.rightzhong.getChild("rightxiao");
		this.crawl = this.rightxiao.getChild("crawl");
		this.rightc = this.crawl.getChild("rightc");
		this.leftc = this.crawl.getChild("leftc");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition main = partdefinition.addOrReplaceChild("main", CubeListBuilder.create(), PartPose.offset(0.0F, -18.5F, 0.0F));

		PartDefinition foot = main.addOrReplaceChild("foot", CubeListBuilder.create(), PartPose.offset(-8.0F, 42.5F, 0.0F));

		PartDefinition rightfoot = foot.addOrReplaceChild("rightfoot", CubeListBuilder.create().texOffs(104, 131).addBox(-6.0F, -0.5F, -6.0F, 12.0F, 21.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offset(-5.0F, -20.5F, 0.0F));

		PartDefinition leftfoot = foot.addOrReplaceChild("leftfoot", CubeListBuilder.create().texOffs(56, 131).addBox(-6.0F, -0.5F, -6.0F, 12.0F, 21.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offset(21.0F, -20.5F, 0.0F));

		PartDefinition body = main.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 20.0F, 0.0F));

		PartDefinition body1 = body.addOrReplaceChild("body1", CubeListBuilder.create().texOffs(0, 0).addBox(-22.0F, -23.0F, -12.0F, 44.0F, 23.0F, 24.0F, new CubeDeformation(0.0F))
		.texOffs(0, 121).addBox(-7.0F, -21.0F, -12.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -7.5F, 0.0F));

		PartDefinition head = body1.addOrReplaceChild("head", CubeListBuilder.create().texOffs(128, 47).addBox(-7.0F, -10.0F, 0.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -11.0F, -9.0F));

		PartDefinition body2 = body.addOrReplaceChild("body2", CubeListBuilder.create().texOffs(0, 68).addBox(-11.0F, -3.0F, -7.0F, 22.0F, 5.0F, 14.0F, new CubeDeformation(0.0F))
		.texOffs(0, 47).addBox(-13.0F, 2.0F, -8.0F, 26.0F, 5.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -4.5F, 0.0F));

		PartDefinition arm = body.addOrReplaceChild("arm", CubeListBuilder.create(), PartPose.offset(23.0F, -20.5F, 0.0F));

		PartDefinition leftarm = arm.addOrReplaceChild("leftarm", CubeListBuilder.create().texOffs(56, 102).addBox(-1.0F, -8.0F, -7.0F, 14.0F, 15.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -5.0F, 0.0F));

		PartDefinition leftzhong = leftarm.addOrReplaceChild("leftzhong", CubeListBuilder.create().texOffs(136, 0).addBox(-3.0F, -2.0F, -4.0F, 6.0F, 12.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(6.0F, 7.0F, 0.0F));

		PartDefinition leftxiao = leftzhong.addOrReplaceChild("leftxiao", CubeListBuilder.create().texOffs(72, 68).addBox(-6.0F, -1.0F, -8.0F, 12.0F, 18.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 9.0F, 0.0F));

		PartDefinition drill = leftxiao.addOrReplaceChild("drill", CubeListBuilder.create().texOffs(112, 61).addBox(-2.0F, 0.0F, 4.0F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 149).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 2.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(56, 94).addBox(-5.0F, 0.0F, -2.0F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(112, 47).addBox(4.0F, 0.0F, -2.0F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(112, 58).addBox(-2.0F, 0.0F, -5.0F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(112, 53).addBox(-1.0F, 8.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(32, 149).addBox(-3.0F, 2.0F, -3.0F, 6.0F, 3.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(56, 87).addBox(-2.0F, 5.0F, -2.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 17.0F, 0.0F));

		PartDefinition rightarm = arm.addOrReplaceChild("rightarm", CubeListBuilder.create().texOffs(112, 102).addBox(-13.0F, -8.0F, -7.0F, 14.0F, 15.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offset(-46.0F, -5.0F, 0.0F));

		PartDefinition rightzhong = rightarm.addOrReplaceChild("rightzhong", CubeListBuilder.create().texOffs(136, 20).addBox(-3.0F, -2.0F, -4.0F, 6.0F, 12.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(-6.0F, 7.0F, 0.0F));

		PartDefinition rightxiao = rightzhong.addOrReplaceChild("rightxiao", CubeListBuilder.create().texOffs(0, 87).addBox(-6.0F, -0.9527F, -8.3039F, 12.0F, 18.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 9.0F, 0.0F));

		PartDefinition crawl = rightxiao.addOrReplaceChild("crawl", CubeListBuilder.create(), PartPose.offset(0.0F, 17.0473F, -0.3039F));

		PartDefinition rightc = crawl.addOrReplaceChild("rightc", CubeListBuilder.create().texOffs(84, 47).addBox(-2.0F, -2.0F, -5.0F, 4.0F, 11.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.0F, 0.0F, 0.0F));

		PartDefinition leftc = crawl.addOrReplaceChild("leftc", CubeListBuilder.create().texOffs(128, 75).addBox(-2.0F, -2.0F, -5.0F, 4.0F, 11.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(3.0F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 256, 256);
	}

	@Override
	public void setupAnim(ForgingPressEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.root().getAllParts().forEach(ModelPart::resetPose);
		this.animateWalk(Forging_Press_Animation.move, limbSwing, limbSwingAmount, 1.0F, 1.0F);
		this.animate(entity.getAnimationState("idle"), Forging_Press_Animation.idle, ageInTicks, 1.0F);
		this.animate(entity.getAnimationState("drill"), Forging_Press_Animation.drill, ageInTicks, 1.0F);
		this.animate(entity.getAnimationState("attackleft"), Forging_Press_Animation.attackleft, ageInTicks, 1.0F);
		this.animate(entity.getAnimationState("attackright"), Forging_Press_Animation.attackright, ageInTicks, 1.0F);
		this.animate(entity.getAnimationState("eq"), Forging_Press_Animation.eq, ageInTicks, 1.0F);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		main.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
	public ModelPart root() {
		return this.root;
	}
}