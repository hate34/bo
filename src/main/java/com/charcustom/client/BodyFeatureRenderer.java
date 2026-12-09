package com.charcustom.client;

import com.charcustom.data.BodyComponents;
import com.charcustom.model.HipsModel;
import com.charcustom.model.ChestModel;
import com.charcustom.model.AppendageModel;
import com.charcustom.size.BodySize;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Identifier;

/**
 * Feature renderer that draws Appendage + Chest + Hips on any LivingEntity
 * using the sizes defined in BodyComponents.
 */
public class BodyFeatureRenderer<T extends LivingEntity, M extends EntityModel<T>> extends FeatureRenderer<T, M> {

	private final AppendageModel<T> AppendageModel;
	private final ChestModel<T> ChestModel;
	private final HipsModel<T> hipsModel;

	// Placeholder textures - replace with real 16x16 PNGs later
	private static final Identifier APPENDAGE_TEX = Identifier.of("charcustom", "textures/entity/appendage.png");
	private static final Identifier CHEST_TEX = Identifier.of("charcustom", "textures/entity/chest.png");
	private static final Identifier HIPS_TEX = Identifier.of("charcustom", "textures/entity/hips.png");

	public BodyFeatureRenderer(FeatureRendererContext<T, M> context,
								   AppendageModel<T> AppendageModel,
								   ChestModel<T> ChestModel,
								   HipsModel<T> hipsModel) {
		super(context);
		this.AppendageModel = AppendageModel;
		this.ChestModel = ChestModel;
		this.hipsModel = hipsModel;
	}

	@Override
	public void render(MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light,
					   T entity, float limbAngle, float limbDistance, float tickDelta,
					   float animationProgress, float headYaw, float headPitch) {

		BodySize AppendageSize = BodyComponents.getAppendageSize(entity);
		BodySize ChestSize = BodyComponents.getChestSize(entity);
		BodySize hipsSize = BodyComponents.getHipsSize(entity);

		// Appendage
		AppendageModel.setSize(AppendageSize);
		AppendageModel.setAngles(entity, limbAngle, limbDistance, animationProgress, headYaw, headPitch);
		VertexConsumer AppendageConsumer = vertexConsumers.getBuffer(RenderLayer.getEntityCutoutNoCull(APPENDAGE_TEX));
		AppendageModel.render(matrices, AppendageConsumer, light, OverlayTexture.DEFAULT_UV, 0xFFFFFFFF);

		// Chest
		ChestModel.setSize(ChestSize);
		ChestModel.setAngles(entity, limbAngle, limbDistance, animationProgress, headYaw, headPitch);
		VertexConsumer ChestConsumer = vertexConsumers.getBuffer(RenderLayer.getEntityCutoutNoCull(CHEST_TEX));
		ChestModel.render(matrices, ChestConsumer, light, OverlayTexture.DEFAULT_UV, 0xFFFFFFFF);

		// Hips
		hipsModel.setSize(hipsSize);
		hipsModel.setAngles(entity, limbAngle, limbDistance, animationProgress, headYaw, headPitch);
		VertexConsumer hipsConsumer = vertexConsumers.getBuffer(RenderLayer.getEntityCutoutNoCull(HIPS_TEX));
		hipsModel.render(matrices, hipsConsumer, light, OverlayTexture.DEFAULT_UV, 0xFFFFFFFF);
	}
}
