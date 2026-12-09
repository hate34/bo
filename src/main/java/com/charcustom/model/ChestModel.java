package com.charcustom.model;

import com.charcustom.size.BodySize;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;

/**
 * Reconstructed from the provided Bedrock models
 * Chest_small / medium / big
 */
public class ChestModel<T extends LivingEntity> extends EntityModel<T> {

	private final ModelPart root;
	private final ModelPart small;
	private final ModelPart medium;
	private final ModelPart big;

	public ChestModel(ModelPart root) {
		this.root = root;
		this.small = root.getChild("Chest_small");
		this.medium = root.getChild("Chest_medium");
		this.big = root.getChild("Chest_big");
	}

	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData root = modelData.getRoot();

		// SMALL
		ModelPartData s = root.addChild("Chest_small",
			ModelPartBuilder.create()
				.uv(0, 0).cuboid(-4.25f, -3f, -2f, 4f, 4f, 3f)
				.uv(0, 7).cuboid(0.25f, -3f, -2f, 4f, 4f, 3f),
			ModelTransform.of(0f, 19f, -2f, (float) Math.toRadians(7.5), 0f, 0f));

		// MEDIUM
		ModelPartData m = root.addChild("Chest_medium",
			ModelPartBuilder.create()
				.uv(0, 0).cuboid(-4.25f, -3f, -3f, 4f, 4f, 4f)
				.uv(0, 7).cuboid(0.25f, -3f, -3f, 4f, 4f, 4f),
			ModelTransform.of(0f, 19f, -2f, (float) Math.toRadians(12.5), 0f, 0f));

		// BIG
		ModelPartData b = root.addChild("Chest_big",
			ModelPartBuilder.create()
				.uv(0, 0).cuboid(-4.25f, -3f, -5f, 4f, 4f, 6f)
				.uv(0, 7).cuboid(0.25f, -3f, -5f, 4f, 4f, 6f),
			ModelTransform.of(0f, 19f, -2f, (float) Math.toRadians(25), 0f, 0f));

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
