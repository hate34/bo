package com.charcustom.mixin;

import com.charcustom.client.BodyFeatureRenderer;
import com.charcustom.client.CharCustomClient;
import com.charcustom.model.HipsModel;
import com.charcustom.model.ChestModel;
import com.charcustom.model.AppendageModel;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.VillagerEntityRenderer;
import net.minecraft.client.render.entity.model.VillagerResemblingModel;
import net.minecraft.entity.passive.VillagerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(VillagerEntityRenderer.class)
public abstract class VillagerEntityRendererMixin extends LivingEntityRenderer<VillagerEntity, VillagerResemblingModel<VillagerEntity>> {

	public VillagerEntityRendererMixin(EntityRendererFactory.Context ctx, VillagerResemblingModel<VillagerEntity> model, float shadowRadius) {
		super(ctx, model, shadowRadius);
	}

	@Inject(method = "<init>", at = @At("RETURN"))
	private void addFeatures(EntityRendererFactory.Context ctx, CallbackInfo ci) {
		AppendageModel<VillagerEntity> Appendage = new AppendageModel<>(ctx.getPart(CharCustomClient.APPENDAGE_LAYER));
		ChestModel<VillagerEntity> Chest = new ChestModel<>(ctx.getPart(CharCustomClient.CHEST_LAYER));
		HipsModel<VillagerEntity> Hips = new HipsModel<>(ctx.getPart(CharCustomClient.HIPS_LAYER));
		this.addFeature(new BodyFeatureRenderer<>(this, Appendage, Chest, Hips));
	}
}
