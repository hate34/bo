package com.charcustom.command;

import com.charcustom.interaction.InteractionHandler;
import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public class BodyCommands {

	public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
		dispatcher.register(CommandManager.literal("body")
			.then(CommandManager.literal("active")
				.executes(ctx -> {
					ServerPlayerEntity player = ctx.getSource().getPlayer();
					if (player == null) return 0;

					InteractionHandler.tryEnterCustom(player);
					return 1;
				})
			)
			.then(CommandManager.literal("clear")
				.executes(ctx -> {
					ServerPlayerEntity player = ctx.getSource().getPlayer();
					if (player == null) return 0;

					InteractionHandler.clearActive(player);
					player.sendMessage(Text.literal("Stato active rimosso.").formatted(Formatting.GRAY), false);
					return 1;
				})
			)
			.then(CommandManager.literal("status")
				.executes(ctx -> {
					ServerPlayerEntity player = ctx.getSource().getPlayer();
					if (player == null) return 0;

					boolean active = InteractionHandler.isActive(player);
					player.sendMessage(Text.literal("Aroused: " + (active ? "SÌ" : "NO"))
						.formatted(active ? Formatting.LIGHT_PURPLE : Formatting.GRAY), false);
					return 1;
				})
			)
		);
	}
}
