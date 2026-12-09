package com.charcustom.client;

import com.charcustom.CharCustomMod;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.util.Identifier;

public class CharCustomModelLayers {
	public static final EntityModelLayer APPENDAGE = new EntityModelLayer(Identifier.of(CharCustomMod.MOD_ID, "appendage"), "main");
	public static final EntityModelLayer CHEST = new EntityModelLayer(Identifier.of(CharCustomMod.MOD_ID, "chest"), "main");
	public static final EntityModelLayer HIPS = new EntityModelLayer(Identifier.of(CharCustomMod.MOD_ID, "hips"), "main");

	public static void register() {
		// Model layers are registered via EntityModelLayerRegistry in newer Fabric.
		// Placeholder - actual registration happens in mixins / model providers.
		CharCustomMod.LOGGER.info(" model layers prepared");
	}
}
