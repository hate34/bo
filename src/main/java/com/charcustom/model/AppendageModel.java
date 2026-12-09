package com.charcustom.model;

import com.charcustom.size.BodySize;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;

/**
 * Reconstructed from the provided Bedrock .geo.json / .bbmodel
 * appendage_small, appendage_medium, appendage_big
 */
public class AppendageModel<T extends LivingEntity> extends EntityModel<T> {

	private final ModelPart root;
	private final ModelPart dickSmall;
	private final ModelPart dickMedium;
	private final ModelPart dickBig;

	public AppendageModel(ModelPart root) {
		this.root = root;
		this.dickSmall = root.getChild("appendage_small");
		this.dickMedium = root.getChild("appendage_medium");
		this.dickBig = root.getChild("appendage_big");
	}

	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData root = modelData.getRoot();

		// === SMALL ===
		ModelPartData small = root.addChild("appendage_small",
			ModelPartBuilder.create()
				// balls
				.uv(0, 0).cuboid(-2f, -2.99f, -1.0f, 4f, 3f, 2f)
				// shaft short
				.uv(0, 5).cuboid(-1f, -1.41f, -1.5f, 2f, 2f, 2f),
			ModelTransform.of(0f, 13f, -2f, (float) Math.toRadians(-5), 0f, 0f));

		// === MEDIUM ===
		ModelPartData medium = root.addChild("appendage_medium",
			ModelPartBuilder.create()
				.uv(0, 0).cuboid(-2f, -2.99f, -1.0f, 4f, 3f, 2f)
				.uv(0, 5).cuboid(-1f, -1.41f, -6.5f, 2f, 2f, 7f),
			ModelTransform.of(0f, 13f, -2f, (float) Math.toRadians(27.5), 0f, 0f));

		// === BIG ===
		ModelPartData big = root.addChild("appendage_big",
			ModelPartBuilder.create()
				// thicker balls
				.uv(0, 0).cuboid(-3f, -5.0f, -2.0f, 6f, 5f, 2f)
				// long shaft
				.uv(0, 5).cuboid(-1f, -1.41f, -9.5f, 2f, 2f, 10f),
			ModelTransform.of(0f, 13f, -2f, (float) Math.toRadians(42.5), 0f, 0f));

		return TexturedModelData.of(modelData, 16, 16);
	}

	public void setSize(BodySize size) {
		dickSmall.visible = size == BodySize.SMALL;
		dickMedium.visible = size == BodySize.MEDIUM;
		dickBig.visible = size == BodySize.BIG;
	}

	@Override
	public void setAngles(T entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
		// Simple idle bob can be added later
	}

	@Override
	public void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay, int color) {
		root.render(matrices, vertices, light, overlay, color);
	}
}
