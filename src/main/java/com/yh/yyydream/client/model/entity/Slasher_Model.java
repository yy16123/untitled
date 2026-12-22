package com.yh.yyydream.client.model.entity;// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.yh.yyydream.client.animation.Dreadstar_Animation;
import com.yh.yyydream.client.animation.Slasher_Animation;
import com.yh.yyydream.entity.Monsters.SlasherEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;

public class Slasher_Model extends HierarchicalModel<SlasherEntity> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("yyydream", "slasher_model"), "main");
	private final ModelPart bone;
	private final ModelPart root;
	private final ModelPart xia;
	private final ModelPart rightleg;
	private final ModelPart rightlil;
	private final ModelPart rightfoot;
	private final ModelPart leftleg;
	private final ModelPart leftlil;
	private final ModelPart leftfoot;
	private final ModelPart body;
	private final ModelPart body1;
	private final ModelPart body2;
	private final ModelPart head;
	private final ModelPart arm;
	private final ModelPart leftarm;
	private final ModelPart leftfor;
	private final ModelPart lefthand;
	private final ModelPart rightarm;
	private final ModelPart rightfor;
	private final ModelPart righthand;

	public Slasher_Model(ModelPart root) {
		this.root = root;
		this.bone = root.getChild("bone");
		this.xia = this.bone.getChild("xia");
		this.rightleg = this.xia.getChild("rightleg");
		this.rightlil = this.rightleg.getChild("rightlil");
		this.rightfoot = this.rightlil.getChild("rightfoot");
		this.leftleg = this.xia.getChild("leftleg");
		this.leftlil = this.leftleg.getChild("leftlil");
		this.leftfoot = this.leftlil.getChild("leftfoot");
		this.body = this.bone.getChild("body");
		this.body1 = this.body.getChild("body1");
		this.body2 = this.body1.getChild("body2");
		this.head = this.body2.getChild("head");
		this.arm = this.body1.getChild("arm");
		this.leftarm = this.arm.getChild("leftarm");
		this.leftfor = this.leftarm.getChild("leftfor");
		this.lefthand = this.leftfor.getChild("lefthand");
		this.rightarm = this.arm.getChild("rightarm");
		this.rightfor = this.rightarm.getChild("rightfor");
		this.righthand = this.rightfor.getChild("righthand");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(-7.0F, 24.0F, 1.0F));

		PartDefinition xia = bone.addOrReplaceChild("xia", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -1.0F));

		PartDefinition rightleg = xia.addOrReplaceChild("rightleg", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5F, -35.5F, -0.5F, 0.0F, 0.0F, 0.0052F));

		PartDefinition rightleg_r1 = rightleg.addOrReplaceChild("rightleg_r1", CubeListBuilder.create().texOffs(56, 0).addBox(-3.0F, -14.0F, -3.0F, 6.0F, 15.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 9.5F, -1.5F, -0.1309F, 0.0F, 0.0F));

		PartDefinition rightlil = rightleg.addOrReplaceChild("rightlil", CubeListBuilder.create(), PartPose.offset(0.0F, 10.0F, -1.5F));

		PartDefinition rightlil_r1 = rightlil.addOrReplaceChild("rightlil_r1", CubeListBuilder.create().texOffs(40, 18).addBox(-3.0F, -26.0F, -1.5F, 4.0F, 27.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 23.5F, 2.5F, 0.1309F, 0.0F, 0.0F));

		PartDefinition rightfoot = rightlil.addOrReplaceChild("rightfoot", CubeListBuilder.create().texOffs(24, 70).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 3.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(90, 76).addBox(-2.5F, 1.0F, -8.0F, 5.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 22.5F, 3.0F));

		PartDefinition leftleg = xia.addOrReplaceChild("leftleg", CubeListBuilder.create(), PartPose.offsetAndRotation(14.5F, -35.5F, -0.5F, 0.0F, 0.0F, -0.0052F));

		PartDefinition leftleg_r1 = leftleg.addOrReplaceChild("leftleg_r1", CubeListBuilder.create().texOffs(0, 55).addBox(-3.0F, -14.0F, -3.0F, 6.0F, 15.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 9.5F, -1.5F, -0.1309F, 0.0F, 0.0F));

		PartDefinition leftlil = leftleg.addOrReplaceChild("leftlil", CubeListBuilder.create(), PartPose.offset(0.0F, 10.0F, -1.5F));

		PartDefinition leftlil_r1 = leftlil.addOrReplaceChild("leftlil_r1", CubeListBuilder.create().texOffs(24, 18).addBox(-1.0F, -26.0F, -1.5F, 4.0F, 27.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 23.5F, 2.5F, 0.1309F, 0.0F, 0.0F));

		PartDefinition leftfoot = leftlil.addOrReplaceChild("leftfoot", CubeListBuilder.create().texOffs(56, 34).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 3.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(90, 81).addBox(-2.5F, 1.0F, -8.0F, 5.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 22.5F, 3.0F));

		PartDefinition body = bone.addOrReplaceChild("body", CubeListBuilder.create().texOffs(54, 70).addBox(-5.0F, -2.5F, -2.5F, 10.0F, 5.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(86, 32).addBox(-2.0F, -11.5F, -1.5F, 4.0F, 10.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(7.0F, -35.5F, -1.5F));

		PartDefinition body1 = body.addOrReplaceChild("body1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -8.5F, 0.0F, 0.2618F, 0.0F, 0.0F));

		PartDefinition body2 = body1.addOrReplaceChild("body2", CubeListBuilder.create().texOffs(56, 21).addBox(-5.0F, -8.0F, -2.5F, 10.0F, 8.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(84, 65).addBox(-14.0F, -18.0F, -2.5F, 5.0F, 6.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(12, 88).addBox(-7.0F, -18.0F, 3.5F, 4.0F, 8.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(86, 21).addBox(9.0F, -18.0F, -2.5F, 5.0F, 6.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(-9.0F, -19.0F, -3.5F, 18.0F, 11.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(0, 88).addBox(3.0F, -18.0F, 3.5F, 4.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition head = body2.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 76).addBox(-4.0F, -4.0F, -1.0F, 8.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -13.0F, -4.5F));

		PartDefinition arm = body1.addOrReplaceChild("arm", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -16.0F, -0.5F, -0.0873F, 0.0F, 0.0F));

		PartDefinition leftarm = arm.addOrReplaceChild("leftarm", CubeListBuilder.create().texOffs(50, 49).addBox(-1.0F, -6.5F, -3.5F, 5.0F, 13.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.0F, 1.5F, 0.0F, 0.0F, 0.0F, -0.1745F));

		PartDefinition leftfor = leftarm.addOrReplaceChild("leftfor", CubeListBuilder.create().texOffs(54, 80).addBox(-1.5F, -2.0F, -2.0F, 3.0F, 17.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(1.5F, 6.5F, 0.5F));

		PartDefinition lefthand = leftfor.addOrReplaceChild("lefthand", CubeListBuilder.create().texOffs(76, 55).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(68, 80).addBox(-2.5F, 3.0F, -3.0F, 5.0F, 5.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(0, 18).addBox(0.0F, 8.0F, -3.0F, 0.0F, 31.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 13.0F, 0.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition rightarm = arm.addOrReplaceChild("rightarm", CubeListBuilder.create().texOffs(24, 49).addBox(-4.0F, -6.5F, -3.5F, 5.0F, 13.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.0F, 1.5F, 0.0F, 0.0F, 0.0F, 0.1745F));

		PartDefinition rightfor = rightarm.addOrReplaceChild("rightfor", CubeListBuilder.create().texOffs(80, 0).addBox(-1.5F, -2.0F, -2.0F, 3.0F, 17.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.5F, 6.5F, 0.5F));

		PartDefinition righthand = rightfor.addOrReplaceChild("righthand", CubeListBuilder.create().texOffs(12, 18).addBox(0.0F, 8.0F, -3.0F, 0.0F, 31.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(76, 45).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(24, 81).addBox(-2.5F, 3.0F, -3.0F, 5.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 13.0F, 0.0F, -0.3927F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(SlasherEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.root().getAllParts().forEach(ModelPart::resetPose);
		this.animateWalk(Slasher_Animation.move, limbSwing, limbSwingAmount, 1.0F, 1.0F);

		this.animate(entity.getAnimationState("idle"), Slasher_Animation.idle, ageInTicks, 1.0F);
		this.animate(entity.getAnimationState("attackleft"), Slasher_Animation.attackleft, ageInTicks, 1.0F);
		this.animate(entity.getAnimationState("attackright"), Slasher_Animation.attackright, ageInTicks, 1.0F);
		this.animate(entity.getAnimationState("spin"), Slasher_Animation.spin, ageInTicks, 1.0F);
		this.animate(entity.getAnimationState("jump"), Slasher_Animation.jump, ageInTicks, 1.0F);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
	public ModelPart root() {
		return this.root;
	}
}