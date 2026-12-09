package com.charcustom.model;

import com.charcustom.size.BodySize;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;

/**
 * Reconstructed from the provided Bedrock models
 * hips_small / medium / big
 */
public class HipsModel<T extends LivingEntity> extends EntityModel<T> {

	private final ModelPart root;
	private final ModelPart small;
	private final ModelPart medium;
	private final ModelPart big;

	public HipsModel(ModelPart root) {
		this.root = root;
		this.small = root.getChild("hips_small");
		this.medium = root.getChild("hips_medium");
		this.big = root.getChild("hips_big");
	}

	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData root = modelData.getRoot();

		// SMALL
		ModelPartData s = root.addChild("hips_small",
			ModelPartBuilder.create()
				.uv(0, 0).cuboid(-4.5f, -2f, -2f, 4.75f, 5f, 4f)
				.uv(0, 0).cuboid(-0.25f, -2f, -2f, 4.75f, 5f, 4f),
			ModelTransform.of(0f, 10f, 1f, (float) Math.toRadians(-5), 0f, 0f));

		// MEDIUM
		ModelPartData m = root.addChild("hips_medium",
			ModelPartBuilder.create()
				.uv(0, 0).cuboid(-5.5f, -2.92f, -2.18f, 5.75f, 6f, 5f)
				.uv(0, 0).cuboid(-0.25f, -2.92f, -2.18f, 5.75f, 6f, 5f),
			ModelTransform.of(0f, 10f, 1f, (float) Math.toRadians(-5), 0f, 0f));

		// BIG
		ModelPartData b = root.addChild("hips_big",
			ModelPartBuilder.create()
				.uv(0, 0).cuboid(-6.5f, -3.92f, -2.18f, 6.75f, 7f, 6f)
				.uv(0, 0).cuboid(-0.25f, -3.92f, -2.18f, 6.75f, 7f, 6f),
			ModelTransform.of(0f, 10f, 1f, (float) Math.toRadians(2.5), 0f, 0f));

		return TexturedModelData.of(modelData, 16, 16);
	}

	public void setSize(BodySize size) {
		small.visible = size == BodySize.SMALL;
		medium.visible = size == BodySize.MEDIUM;
		big.visible = size == BodySize.BIG;
	}

	@Override
	public void setAngles(T entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {}

	@Override
	public void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay, int color) {
		root.render(matrices, vertices, light, overlay, color);
	}
}
