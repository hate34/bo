package com.charcustom.client;

import com.charcustom.CharCustomMod;
import com.charcustom.model.HipsModel;
import com.charcustom.model.ChestModel;
import com.charcustom.model.AppendageModel;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.util.Identifier;

@Environment(EnvType.CLIENT)
public class CharCustomClient implements ClientModInitializer {

	public static final EntityModelLayer APPENDAGE_LAYER = new EntityModelLayer(Identifier.of(CharCustomMod.MOD_ID, "appendage"), "main");
	public static final EntityModelLayer CHEST_LAYER = new EntityModelLayer(Identifier.of(CharCustomMod.MOD_ID, "chest"), "main");
	public static final EntityModelLayer HIPS_LAYER = new EntityModelLayer(Identifier.of(CharCustomMod.MOD_ID, "hips"), "main");

	@Override
	public void onInitializeClient() {
		EntityModelLayerRegistry.registerModelLayer(APPENDAGE_LAYER, AppendageModel::getTexturedModelData);
		EntityModelLayerRegistry.registerModelLayer(CHEST_LAYER, ChestModel::getTexturedModelData);
		EntityModelLayerRegistry.registerModelLayer(HIPS_LAYER, HipsModel::getTexturedModelData);

		CharCustomMod.LOGGER.info(" client models registered (Java 25)");
	}
}
