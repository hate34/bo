package com.charcustom.interaction;

import com.charcustom.CharCustomMod;
import net.minecraft.entity.mob.PillagerEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.util.math.Box;

/**
 * Pillagers will seek nearby Villagers and "fuck" them (interaction within the mod lore).
 * Skeleton implementation - expand with goals, animations, cooldowns.
 */
public class PillagerBehaviorHandler {

	public static final double SEEK_RANGE = 12.0;
	public static final int COOLDOWN_TICKS = 20 * 30; // 30 seconds

	public static void tick(PillagerEntity pillager) {
		if (pillager.getWorld().isClient) return;
		if (pillager.age % 40 != 0) return; // check every 2 seconds

		Box box = pillager.getBoundingBox().expand(SEEK_RANGE);
		var villagers = pillager.getWorld().getEntitiesByClass(VillagerEntity.class, box, v -> v.isAlive() && !v.isBaby());

		if (!villagers.isEmpty()) {
			VillagerEntity target = villagers.get(0);
			// Simple approach: move towards and "interact"
			if (pillager.squaredDistanceTo(target) < 4.0) {
				// In range - perform interaction (placeholder)
				CharCustomMod.LOGGER.debug("Pillager {} is fucking Villager {}", pillager.getId(), target.getId());
				// Here you would trigger animation, particles, sound, temporary immobilize, etc.
			} else {
				pillager.getNavigation().startMovingTo(target, 1.1);
			}
		}
	}
}
