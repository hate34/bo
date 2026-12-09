package com.charcustom.interaction;

import com.charcustom.CharCustomMod;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

/**
 * Handles interaction defeat logic.
 * When the player is low on health and presses a key / uses a command,
 * they enter "active" state and can be fucked by nearby compatible entities.
 *
 * This is a skeleton - expand with actual animation states, particles, sounds, etc.
 */
public class InteractionHandler {

	public static final String ACTIVE_TAG = "body_active";

	public static void tryEnterCustom(PlayerEntity player) {
		if (player.getHealth() > player.getMaxHealth() * 0.35f) {
			if (player instanceof ServerPlayerEntity serverPlayer) {
				serverPlayer.sendMessage(Text.literal("Sei ancora troppo in forze... lasciati colpire di più per eccitarti.")
					.formatted(Formatting.LIGHT_PURPLE), true);
			}
			return;
		}

		player.addCommandTag(ACTIVE_TAG);
		if (player instanceof ServerPlayerEntity serverPlayer) {
			serverPlayer.sendMessage(Text.literal("Ti sei arreso interactionmente... sei eccitato e pronto.")
				.formatted(Formatting.LIGHT_PURPLE), false);
		}
		CharCustomMod.LOGGER.info("Player {} entered interaction active state", player.getName().getString());
	}

	public static boolean isActive(PlayerEntity player) {
		return player.getCommandTags().contains(ACTIVE_TAG);
	}

	public static void clearActive(PlayerEntity player) {
		player.removeCommandTag(ACTIVE_TAG);
	}
}
