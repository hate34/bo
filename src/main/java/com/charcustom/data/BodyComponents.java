package com.charcustom.data;

import com.charcustom.CharCustomMod;
import com.charcustom.size.BodySize;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.PillagerEntity;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;

/**
 * Default body sizes for each entity type.
 * Player: Small Appendage / Medium Chest / Medium Hips
 * Zombie: Medium Appendage / Small Chest / Small Hips
 * Villager: Small Appendage / Big Chest / Big Hips
 * Pillager: Big Appendage / Small Chest / Small Hips
 */
public class BodyComponents {

	public static final Identifier APPENDAGE_SIZE = Identifier.of(CharCustomMod.MOD_ID, "appendage_size");
	public static final Identifier CHEST_SIZE = Identifier.of(CharCustomMod.MOD_ID, "chest_size");
	public static final Identifier HIPS_SIZE = Identifier.of(CharCustomMod.MOD_ID, "hips_size");

	public static void register() {
		// In 26.4 we use simple static defaults + NBT persistence via mixins.
		// For full component system one would use Fabric Data Attachment API.
		CharCustomMod.LOGGER.info(" body size components registered");
	}

	public static BodySize getAppendageSize(LivingEntity entity) {
		if (entity instanceof PlayerEntity) return BodySize.SMALL;
		if (entity instanceof ZombieEntity) return BodySize.MEDIUM;
		if (entity instanceof VillagerEntity) return BodySize.SMALL;
		if (entity instanceof PillagerEntity) return BodySize.BIG;
		return BodySize.MEDIUM;
	}

	public static BodySize getChestSize(LivingEntity entity) {
		if (entity instanceof PlayerEntity) return BodySize.MEDIUM;
		if (entity instanceof ZombieEntity) return BodySize.SMALL;
		if (entity instanceof VillagerEntity) return BodySize.BIG;
		if (entity instanceof PillagerEntity) return BodySize.SMALL;
		return BodySize.MEDIUM;
	}

	public static BodySize getHipsSize(LivingEntity entity) {
		if (entity instanceof PlayerEntity) return BodySize.MEDIUM;
		if (entity instanceof ZombieEntity) return BodySize.SMALL;
		if (entity instanceof VillagerEntity) return BodySize.BIG;
		if (entity instanceof PillagerEntity) return BodySize.SMALL;
		return BodySize.MEDIUM;
	}
}
