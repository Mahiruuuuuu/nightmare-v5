package com.nightmare.client;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class ParasiteModel extends EntityModel<ParasiteState> {
	private final ModelPart bug;
	private final ModelPart growth;

	public ParasiteModel(ModelPart root) {
		super(root);
		bug = root.getChild("bug");
		growth = root.getChild("growth");
	}

	public static LayerDefinition mesh() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition bug = root.addOrReplaceChild("bug", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
		bug.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-3F, -2F, -5F, 6F, 4F, 5F).texOffs(100, 4).addBox(-3F, 2F, -5F, 1F, 2F, 1F).texOffs(100, 4).addBox(-1F, 2F, -5F, 1F, 2F, 1F).texOffs(100, 4).addBox(1F, 2F, -5F, 1F, 2F, 1F),
				PartPose.offsetAndRotation(0F, 19F, -2F, 0F, 0F, 0F));
		bug.addOrReplaceChild("abdomen", CubeListBuilder.create().texOffs(0, 40).addBox(-4F, -4F, 0F, 8F, 6F, 9F).texOffs(40, 80).addBox(-3F, -7F, 2F, 4F, 4F, 4F).texOffs(60, 80).addBox(1F, -6F, 5F, 3F, 3F, 3F).texOffs(20, 90).addBox(-5F, -3F, 6F, 3F, 3F, 3F),
				PartPose.offsetAndRotation(0F, 19F, -1F, 0F, 0F, 0F));
		bug.addOrReplaceChild("leg_0", CubeListBuilder.create().texOffs(40, 20).addBox(-9F, -0.5F, -0.5F, 9F, 1F, 1F).texOffs(60, 20).addBox(-9F, 0F, -0.5F, 1F, 6F, 1F),
				PartPose.offsetAndRotation(-3F, 19F, -4F, 0F, 0F, 0F));
		bug.addOrReplaceChild("leg_1", CubeListBuilder.create().texOffs(40, 20).addBox(0F, -0.5F, -0.5F, 9F, 1F, 1F).texOffs(60, 20).addBox(8F, 0F, -0.5F, 1F, 6F, 1F),
				PartPose.offsetAndRotation(3F, 19F, -4F, 0F, 0F, 0F));
		bug.addOrReplaceChild("leg_2", CubeListBuilder.create().texOffs(40, 20).addBox(-9F, -0.5F, -0.5F, 9F, 1F, 1F).texOffs(60, 20).addBox(-9F, 0F, -0.5F, 1F, 6F, 1F),
				PartPose.offsetAndRotation(-3F, 19F, -1F, 0F, 0F, 0F));
		bug.addOrReplaceChild("leg_3", CubeListBuilder.create().texOffs(40, 20).addBox(0F, -0.5F, -0.5F, 9F, 1F, 1F).texOffs(60, 20).addBox(8F, 0F, -0.5F, 1F, 6F, 1F),
				PartPose.offsetAndRotation(3F, 19F, -1F, 0F, 0F, 0F));
		bug.addOrReplaceChild("leg_4", CubeListBuilder.create().texOffs(40, 20).addBox(-9F, -0.5F, -0.5F, 9F, 1F, 1F).texOffs(60, 20).addBox(-9F, 0F, -0.5F, 1F, 6F, 1F),
				PartPose.offsetAndRotation(-3F, 19F, 2F, 0F, 0F, 0F));
		bug.addOrReplaceChild("leg_5", CubeListBuilder.create().texOffs(40, 20).addBox(0F, -0.5F, -0.5F, 9F, 1F, 1F).texOffs(60, 20).addBox(8F, 0F, -0.5F, 1F, 6F, 1F),
				PartPose.offsetAndRotation(3F, 19F, 2F, 0F, 0F, 0F));
		bug.addOrReplaceChild("leg_6", CubeListBuilder.create().texOffs(40, 20).addBox(-9F, -0.5F, -0.5F, 9F, 1F, 1F).texOffs(60, 20).addBox(-9F, 0F, -0.5F, 1F, 6F, 1F),
				PartPose.offsetAndRotation(-3F, 19F, 5F, 0F, 0F, 0F));
		bug.addOrReplaceChild("leg_7", CubeListBuilder.create().texOffs(40, 20).addBox(0F, -0.5F, -0.5F, 9F, 1F, 1F).texOffs(60, 20).addBox(8F, 0F, -0.5F, 1F, 6F, 1F),
				PartPose.offsetAndRotation(3F, 19F, 5F, 0F, 0F, 0F));
		bug.addOrReplaceChild("fang_0", CubeListBuilder.create().texOffs(98, 4).addBox(-0.5F, -0.5F, -5F, 1F, 1F, 5F).texOffs(98, 4).addBox(0.5F, -0.5F, -6F, 1F, 1F, 2F),
				PartPose.offsetAndRotation(-2F, 21F, -6F, 0.2F, 0F, 0F));
		bug.addOrReplaceChild("fang_1", CubeListBuilder.create().texOffs(98, 4).addBox(-0.5F, -0.5F, -5F, 1F, 1F, 5F).texOffs(98, 4).addBox(-1.5F, -0.5F, -6F, 1F, 1F, 2F),
				PartPose.offsetAndRotation(2F, 21F, -6F, 0.2F, 0F, 0F));
		bug.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(40, 60).addBox(-1.5F, -1.5F, 0F, 3F, 3F, 5F).texOffs(56, 60).addBox(-1F, -1F, 5F, 2F, 2F, 5F).texOffs(100, 4).addBox(-0.5F, -0.5F, 10F, 1F, 1F, 4F),
				PartPose.offsetAndRotation(0F, 18F, 7F, 0.6F, 0F, 0F));
		PartDefinition growth = root.addOrReplaceChild("growth", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0F, 24F, 0F, 0F, 0F, 0F));
		growth.addOrReplaceChild("t_0", CubeListBuilder.create().texOffs(40, 60).addBox(-1.5F, -9F, -1.5F, 3F, 9F, 3F).texOffs(56, 60).addBox(-1F, -16F, -1F, 2F, 7F, 2F).texOffs(100, 4).addBox(-0.5F, -20F, -0.5F, 1F, 4F, 1F),
				PartPose.offsetAndRotation(-7F, -13F, 3F, 0.5F, -0.7F, -0.9F));
		growth.addOrReplaceChild("t_1", CubeListBuilder.create().texOffs(40, 60).addBox(-1.5F, -9F, -1.5F, 3F, 9F, 3F).texOffs(56, 60).addBox(-1F, -16F, -1F, 2F, 7F, 2F).texOffs(100, 4).addBox(-0.5F, -20F, -0.5F, 1F, 4F, 1F),
				PartPose.offsetAndRotation(7F, -13F, 3F, 0.5F, 0.7F, 0.9F));
		growth.addOrReplaceChild("t_2", CubeListBuilder.create().texOffs(40, 60).addBox(-1.5F, -9F, -1.5F, 3F, 9F, 3F).texOffs(56, 60).addBox(-1F, -16F, -1F, 2F, 7F, 2F).texOffs(100, 4).addBox(-0.5F, -20F, -0.5F, 1F, 4F, 1F),
				PartPose.offsetAndRotation(-8F, -8F, 5F, 0.2F, -0.4F, -1.4F));
		growth.addOrReplaceChild("t_3", CubeListBuilder.create().texOffs(40, 60).addBox(-1.5F, -9F, -1.5F, 3F, 9F, 3F).texOffs(56, 60).addBox(-1F, -16F, -1F, 2F, 7F, 2F).texOffs(100, 4).addBox(-0.5F, -20F, -0.5F, 1F, 4F, 1F),
				PartPose.offsetAndRotation(8F, -8F, 5F, 0.2F, 0.4F, 1.4F));
		growth.addOrReplaceChild("t_4", CubeListBuilder.create().texOffs(40, 60).addBox(-1.5F, -9F, -1.5F, 3F, 9F, 3F).texOffs(56, 60).addBox(-1F, -16F, -1F, 2F, 7F, 2F).texOffs(100, 4).addBox(-0.5F, -20F, -0.5F, 1F, 4F, 1F),
				PartPose.offsetAndRotation(-3F, -15F, 6F, -0.6F, 0F, -0.4F));
		growth.addOrReplaceChild("t_5", CubeListBuilder.create().texOffs(40, 60).addBox(-1.5F, -9F, -1.5F, 3F, 9F, 3F).texOffs(56, 60).addBox(-1F, -16F, -1F, 2F, 7F, 2F).texOffs(100, 4).addBox(-0.5F, -20F, -0.5F, 1F, 4F, 1F),
				PartPose.offsetAndRotation(4F, -12F, 8F, -1.0F, 0F, 0.4F));
		growth.addOrReplaceChild("t_6", CubeListBuilder.create().texOffs(40, 60).addBox(-1.5F, -9F, -1.5F, 3F, 9F, 3F).texOffs(56, 60).addBox(-1F, -16F, -1F, 2F, 7F, 2F).texOffs(100, 4).addBox(-0.5F, -20F, -0.5F, 1F, 4F, 1F),
				PartPose.offsetAndRotation(-6F, -5F, -6F, 1.9F, 0F, -0.5F));
		growth.addOrReplaceChild("t_7", CubeListBuilder.create().texOffs(40, 60).addBox(-1.5F, -9F, -1.5F, 3F, 9F, 3F).texOffs(56, 60).addBox(-1F, -16F, -1F, 2F, 7F, 2F).texOffs(100, 4).addBox(-0.5F, -20F, -0.5F, 1F, 4F, 1F),
				PartPose.offsetAndRotation(6F, -6F, -6F, 2.1F, 0F, 0.5F));
		growth.addOrReplaceChild("t_8", CubeListBuilder.create().texOffs(40, 60).addBox(-1.5F, -9F, -1.5F, 3F, 9F, 3F).texOffs(56, 60).addBox(-1F, -16F, -1F, 2F, 7F, 2F).texOffs(100, 4).addBox(-0.5F, -20F, -0.5F, 1F, 4F, 1F),
				PartPose.offsetAndRotation(0F, -10F, 9F, -1.4F, 0F, 0F));
		growth.addOrReplaceChild("t_9", CubeListBuilder.create().texOffs(40, 60).addBox(-1.5F, -9F, -1.5F, 3F, 9F, 3F).texOffs(56, 60).addBox(-1F, -16F, -1F, 2F, 7F, 2F).texOffs(100, 4).addBox(-0.5F, -20F, -0.5F, 1F, 4F, 1F),
				PartPose.offsetAndRotation(-2F, -16F, -2F, -0.2F, 0F, -0.8F));
		growth.addOrReplaceChild("s_0", CubeListBuilder.create().texOffs(0, 90).addBox(-4.0F, -4.0F, -4.0F, 8F, 8F, 8F),
				PartPose.offsetAndRotation(-8F, -9F, -3F, 0F, 0F, 0F));
		growth.addOrReplaceChild("s_1", CubeListBuilder.create().texOffs(32, 90).addBox(-3.5F, -3.5F, -3.5F, 7F, 7F, 7F),
				PartPose.offsetAndRotation(8F, -13F, 2F, 0F, 0F, 0F));
		growth.addOrReplaceChild("s_2", CubeListBuilder.create().texOffs(64, 90).addBox(-4.5F, -4.5F, -4.5F, 9F, 9F, 9F),
				PartPose.offsetAndRotation(2F, -7F, 8F, 0F, 0F, 0F));
		growth.addOrReplaceChild("s_3", CubeListBuilder.create().texOffs(96, 90).addBox(-3.0F, -3.0F, -3.0F, 6F, 6F, 6F),
				PartPose.offsetAndRotation(-5F, -15F, 4F, 0F, 0F, 0F));
		growth.addOrReplaceChild("s_4", CubeListBuilder.create().texOffs(0, 90).addBox(-2.5F, -2.5F, -2.5F, 5F, 5F, 5F),
				PartPose.offsetAndRotation(7F, -5F, -5F, 0F, 0F, 0F));
		growth.addOrReplaceChild("s_5", CubeListBuilder.create().texOffs(32, 90).addBox(-3.0F, -3.0F, -3.0F, 6F, 6F, 6F),
				PartPose.offsetAndRotation(-7F, -4F, 5F, 0F, 0F, 0F));
		growth.addOrReplaceChild("s_6", CubeListBuilder.create().texOffs(64, 90).addBox(-2.5F, -2.5F, -2.5F, 5F, 5F, 5F),
				PartPose.offsetAndRotation(3F, -16F, -4F, 0F, 0F, 0F));
		growth.addOrReplaceChild("s_7", CubeListBuilder.create().texOffs(96, 90).addBox(-2.0F, -2.0F, -2.0F, 4F, 4F, 4F),
				PartPose.offsetAndRotation(-2F, -10F, -8F, 0F, 0F, 0F));
		growth.addOrReplaceChild("maw", CubeListBuilder.create().texOffs(0, 70).addBox(-6F, -5F, -2F, 12F, 3F, 4F).texOffs(100, 4).addBox(-6F, -2F, -3F, 1F, 3F, 1F).texOffs(100, 4).addBox(-4F, -2F, -3F, 1F, 3F, 1F).texOffs(100, 4).addBox(-2F, -2F, -3F, 1F, 3F, 1F).texOffs(100, 4).addBox(0F, -2F, -3F, 1F, 3F, 1F).texOffs(100, 4).addBox(2F, -2F, -3F, 1F, 3F, 1F).texOffs(100, 4).addBox(4F, -2F, -3F, 1F, 3F, 1F),
				PartPose.offsetAndRotation(0F, -9F, -8F, 0F, 0F, 0F));
		growth.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(0, 70).addBox(-6F, 0F, -2F, 12F, 3F, 4F).texOffs(100, 4).addBox(-5F, -3F, -3F, 1F, 3F, 1F).texOffs(100, 4).addBox(-3F, -3F, -3F, 1F, 3F, 1F).texOffs(100, 4).addBox(-1F, -3F, -3F, 1F, 3F, 1F).texOffs(100, 4).addBox(1F, -3F, -3F, 1F, 3F, 1F).texOffs(100, 4).addBox(3F, -3F, -3F, 1F, 3F, 1F).texOffs(100, 4).addBox(5F, -3F, -3F, 1F, 3F, 1F),
				PartPose.offsetAndRotation(0F, -7F, -8F, 0.5F, 0F, 0F));
		growth.addOrReplaceChild("eye_0", CubeListBuilder.create().texOffs(40, 60).addBox(-0.5F, -7F, -0.5F, 1F, 7F, 1F).texOffs(0, 0).addBox(-3F, -11F, -3F, 6F, 4F, 5F),
				PartPose.offsetAndRotation(-4F, -14F, -5F, 0.5F, 0F, -0.5F));
		growth.addOrReplaceChild("eye_1", CubeListBuilder.create().texOffs(40, 60).addBox(-0.5F, -7F, -0.5F, 1F, 7F, 1F).texOffs(0, 0).addBox(-3F, -11F, -3F, 6F, 4F, 5F),
				PartPose.offsetAndRotation(5F, -15F, -3F, 0.2F, 0F, 0.6F));
		growth.addOrReplaceChild("eye_2", CubeListBuilder.create().texOffs(40, 60).addBox(-0.5F, -7F, -0.5F, 1F, 7F, 1F).texOffs(0, 0).addBox(-3F, -11F, -3F, 6F, 4F, 5F),
				PartPose.offsetAndRotation(1F, -17F, 1F, -0.2F, 0F, 0.1F));
		growth.addOrReplaceChild("gut_0", CubeListBuilder.create().texOffs(56, 60).addBox(-1F, 0F, -1F, 2F, 7F, 2F).texOffs(20, 90).addBox(-1.5F, 7F, -1.5F, 3F, 3F, 3F),
				PartPose.offsetAndRotation(-8F, -9F, -2F, 0F, 0F, 0F));
		growth.addOrReplaceChild("gut_1", CubeListBuilder.create().texOffs(56, 60).addBox(-1F, 0F, -1F, 2F, 7F, 2F).texOffs(20, 90).addBox(-1.5F, 7F, -1.5F, 3F, 3F, 3F),
				PartPose.offsetAndRotation(8F, -9F, 2F, 0F, 0F, 0F));
		growth.addOrReplaceChild("gut_2", CubeListBuilder.create().texOffs(56, 60).addBox(-1F, 0F, -1F, 2F, 7F, 2F).texOffs(20, 90).addBox(-1.5F, 7F, -1.5F, 3F, 3F, 3F),
				PartPose.offsetAndRotation(1F, -9F, 8F, 0F, 0F, 0F));
		growth.addOrReplaceChild("gut_3", CubeListBuilder.create().texOffs(56, 60).addBox(-1F, 0F, -1F, 2F, 7F, 2F).texOffs(20, 90).addBox(-1.5F, 7F, -1.5F, 3F, 3F, 3F),
				PartPose.offsetAndRotation(-4F, -9F, 7F, 0F, 0F, 0F));
		growth.addOrReplaceChild("limb_0", CubeListBuilder.create().texOffs(40, 20).addBox(-13F, -1F, -1F, 13F, 2F, 2F).texOffs(60, 20).addBox(-13F, 0F, -1F, 2F, 16F, 2F),
				PartPose.offsetAndRotation(-6F, -13F, 3F, 0F, 0F, 0.5F));
		growth.addOrReplaceChild("limb_1", CubeListBuilder.create().texOffs(40, 20).addBox(0F, -1F, -1F, 13F, 2F, 2F).texOffs(60, 20).addBox(11F, 0F, -1F, 2F, 16F, 2F),
				PartPose.offsetAndRotation(6F, -13F, 3F, 0F, 0F, -0.5F));
		growth.addOrReplaceChild("limb_2", CubeListBuilder.create().texOffs(40, 20).addBox(-13F, -1F, -1F, 13F, 2F, 2F).texOffs(60, 20).addBox(-13F, 0F, -1F, 2F, 16F, 2F),
				PartPose.offsetAndRotation(-6F, -13F, 6F, 0F, 0F, 0.5F));
		growth.addOrReplaceChild("limb_3", CubeListBuilder.create().texOffs(40, 20).addBox(0F, -1F, -1F, 13F, 2F, 2F).texOffs(60, 20).addBox(11F, 0F, -1F, 2F, 16F, 2F),
				PartPose.offsetAndRotation(6F, -13F, 6F, 0F, 0F, -0.5F));
		growth.addOrReplaceChild("rider", CubeListBuilder.create().texOffs(0, 40).addBox(-4F, -3F, -4F, 8F, 4F, 9F).texOffs(0, 0).addBox(-3F, -2F, -9F, 6F, 4F, 5F).texOffs(100, 4).addBox(-3F, 2F, -9F, 1F, 2F, 1F).texOffs(100, 4).addBox(-1F, 2F, -9F, 1F, 2F, 1F).texOffs(100, 4).addBox(1F, 2F, -9F, 1F, 2F, 1F),
				PartPose.offsetAndRotation(0F, -17F, 0F, 0F, 0F, 0F));
		return LayerDefinition.create(mesh, 128, 128);
	}

	@Override
	public void setupAnim(ParasiteState state) {
		super.setupAnim(state);
		float age = state.ageInTicks;
		float walk = state.walkAnimationPos * 1.6F;
		float power = Math.max(state.walkAnimationSpeed, 0.15F);
		boolean latched = state.progress > 0.0F;

		bug.visible = state.progress < 1.0F;
		if (latched) bug.y -= state.hostHeight * 16.0F - 3.0F;
		for (int i = 0; i < 8; i++) {
			ModelPart leg = bug.getChild("leg_" + i);
			float side = i % 2 == 0 ? -1.0F : 1.0F;
			leg.zRot += side * (latched ? 0.9F : -0.3F);
			leg.yRot += Mth.sin(walk + i * 2.1F) * power;
		}
		for (int i = 0; i < 2; i++) bug.getChild("fang_" + i).yRot += Mth.sin(age * 0.9F) * (i == 0 ? 0.35F : -0.35F);
		bug.getChild("tail").yRot += Mth.sin(age * 0.5F) * 0.5F;
		ModelPart abdomen = bug.getChild("abdomen");
		abdomen.xScale = abdomen.yScale = 1.0F + Mth.sin(age * 0.45F) * 0.12F;

		growth.visible = latched;
		float size = 0.15F + 0.95F * state.progress;
		growth.xScale = growth.zScale = state.hostWidth * size;
		growth.yScale = state.hostHeight * size;
		// Violent shudder while the change is still spreading.
		if (state.progress < 1.0F) growth.x += Mth.sin(age * 3.1F) * 0.8F;
		for (int i = 0; i < 10; i++) {
			ModelPart tentacle = growth.getChild("t_" + i);
			tentacle.xRot += Mth.sin(age * 0.21F + i) * 0.35F;
			tentacle.zRot += Mth.cos(age * 0.17F + i * 1.7F) * 0.3F;
		}
		for (int i = 0; i < 8; i++) {
			ModelPart sac = growth.getChild("s_" + i);
			sac.xScale = sac.yScale = sac.zScale = 1.0F + Mth.sin(age * 0.3F + i * 1.5F) * 0.2F;
		}
		growth.getChild("jaw").xRot += Mth.abs(Mth.sin(age * 0.25F)) * 0.6F;
		for (int i = 0; i < 3; i++) growth.getChild("eye_" + i).zRot += Mth.sin(age * 0.13F + i * 2) * 0.35F;
		for (int i = 0; i < 4; i++) {
			growth.getChild("gut_" + i).xRot += Mth.sin(age * 0.12F + i) * 0.3F;
			growth.getChild("limb_" + i).yRot += Mth.sin(age * 0.4F + i * 1.6F) * 0.4F;
		}
		growth.getChild("rider").visible = state.progress >= 1.0F;
	}
}
