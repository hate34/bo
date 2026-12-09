package com.charcustom;

import com.charcustom.command.BodyCommands;
import com.charcustom.data.BodyComponents;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CharCustomMod implements ModInitializer {
	public static final String MOD_ID = "charcustom";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info(" Character Custom 1.0.0 loading for Minecraft 26.4 (Java 25)...");

		BodyComponents.register();

		CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
			BodyCommands.register(dispatcher);
		});

		LOGGER.info("Sizes locked:");
		LOGGER.info("  Player   → Appendage SMALL | Chest MEDIUM | Hips MEDIUM");
		LOGGER.info("  Zombie   → Appendage MEDIUM | Chest SMALL | Hips SMALL");
		LOGGER.info("  Villager → Appendage SMALL | Chest BIG | Hips BIG");
		LOGGER.info("  Pillager → Appendage BIG | Chest SMALL | Hips SMALL");
		LOGGER.info("Pillagers will seek Villagers. Use / active when low HP for interaction mode.");
	}
}
