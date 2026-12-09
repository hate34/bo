package com.charcustom.mixin;

import com.charcustom.client.BodyFeatureRenderer;
import com.charcustom.client.CharCustomClient;
import com.charcustom.model.HipsModel;
import com.charcustom.model.ChestModel;
import com.charcustom.model.AppendageModel;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.ZombieEntityRenderer;
import net.minecraft.client.render.entity.model.ZombieEntityModel;
import net.minecraft.entity.mob.ZombieEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ZombieEntityRenderer.class)
public abstract class ZombieEntityRendererMixin extends LivingEntityRenderer<ZombieEntity, ZombieEntityModel<ZombieEntity>> {

	public ZombieEntityRendererMixin(EntityRendererFactory.Context ctx, ZombieEntityModel<ZombieEntity> model, float shadowRadius) {
		super(ctx, model, shadowRadius);
	}

	@Inject(method = "<init>(Lnet/minecraft/client/render/entity/EntityRendererFactory\$Context;Lnet/minecraft/client/render/entity/model/EntityModelLayer;Lnet/minecraft/client/render/entity/model/EntityModelLayer;Lnet/minecraft/client/render/entity/model/EntityModelLayer;)V", at = @At("RETURN"))
	private void addFeatures(EntityRendererFactory.Context ctx, net.minecraft.client.render.entity.model.EntityModelLayer layer, net.minecraft.client.render.entity.model.EntityModelLayer legs, net.minecraft.client.render.entity.model.EntityModelLayer inner, CallbackInfo ci) {
		AppendageModel<ZombieEntity> Appendage = new AppendageModel<>(ctx.getPart(CharCustomClient.APPENDAGE_LAYER));
		ChestModel<ZombieEntity> Chest = new ChestModel<>(ctx.getPart(CharCustomClient.CHEST_LAYER));
		HipsModel<ZombieEntity> Hips = new HipsModel<>(ctx.getPart(CharCustomClient.HIPS_LAYER));
		this.addFeature(new BodyFeatureRenderer<>(this, Appendage, Chest, Hips));
	}
}
