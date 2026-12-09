package com.charcustom.mixin;

import com.charcustom.client.BodyFeatureRenderer;
import com.charcustom.client.CharCustomClient;
import com.charcustom.model.HipsModel;
import com.charcustom.model.ChestModel;
import com.charcustom.model.AppendageModel;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntityRenderer.class)
public abstract class PlayerEntityRendererMixin extends LivingEntityRenderer<AbstractClientPlayerEntity, PlayerEntityModel<AbstractClientPlayerEntity>> {

	public PlayerEntityRendererMixin(EntityRendererFactory.Context ctx, PlayerEntityModel<AbstractClientPlayerEntity> model, float shadowRadius) {
		super(ctx, model, shadowRadius);
	}

	@Inject(method = "<init>", at = @At("RETURN"))
	private void addFeatures(EntityRendererFactory.Context ctx, boolean slim, CallbackInfo ci) {
		AppendageModel<AbstractClientPlayerEntity> Appendage = new AppendageModel<>(ctx.getPart(CharCustomClient.APPENDAGE_LAYER));
		ChestModel<AbstractClientPlayerEntity> Chest = new ChestModel<>(ctx.getPart(CharCustomClient.CHEST_LAYER));
		HipsModel<AbstractClientPlayerEntity> Hips = new HipsModel<>(ctx.getPart(CharCustomClient.HIPS_LAYER));

		this.addFeature(new BodyFeatureRenderer<>(this, Appendage, Chest, Hips));
	}
}
