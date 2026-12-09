package com.charcustom.mixin;

import com.charcustom.client.BodyFeatureRenderer;
import com.charcustom.client.CharCustomClient;
import com.charcustom.model.HipsModel;
import com.charcustom.model.ChestModel;
import com.charcustom.model.AppendageModel;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.PillagerEntityRenderer;
import net.minecraft.client.render.entity.model.IllagerEntityModel;
import net.minecraft.entity.mob.PillagerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PillagerEntityRenderer.class)
public abstract class PillagerEntityRendererMixin extends LivingEntityRenderer<PillagerEntity, IllagerEntityModel<PillagerEntity>> {

	public PillagerEntityRendererMixin(EntityRendererFactory.Context ctx, IllagerEntityModel<PillagerEntity> model, float shadowRadius) {
		super(ctx, model, shadowRadius);
	}

	@Inject(method = "<init>", at = @At("RETURN"))
	private void addFeatures(EntityRendererFactory.Context ctx, CallbackInfo ci) {
		AppendageModel<PillagerEntity> Appendage = new AppendageModel<>(ctx.getPart(CharCustomClient.APPENDAGE_LAYER));
		ChestModel<PillagerEntity> Chest = new ChestModel<>(ctx.getPart(CharCustomClient.CHEST_LAYER));
		HipsModel<PillagerEntity> Hips = new HipsModel<>(ctx.getPart(CharCustomClient.HIPS_LAYER));
		this.addFeature(new BodyFeatureRenderer<>(this, Appendage, Chest, Hips));
	}
}
