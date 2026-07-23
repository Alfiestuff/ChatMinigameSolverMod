package com.chatminigamesolver.client.puzzle;

import com.chatminigamesolver.client.compat.Chat;
import com.chatminigamesolver.client.config.Config;
import com.chatminigamesolver.client.util.Delay;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.chat.GuiMessageSource;
import net.minecraft.network.chat.Component;

public final class Detector {
	private Detector() {
	}

	public static void handle(ChatComponent chat, Component contents, GuiMessageSource source) {
		if (source == GuiMessageSource.SYSTEM_CLIENT) {
			return;
		}

		Config config = Config.get();
		if (!config.autoDetectEnabled) {
			return;
		}

		boolean trusted = source == GuiMessageSource.SYSTEM_SERVER
			|| (source == GuiMessageSource.PLAYER && !config.secureServerMessagesOnly);
		if (!trusted) {
			return;
		}

		String text = contents.getString();
		if (text.isBlank()) {
			return;
		}

		String kind = null;
		String answer = null;

		if (config.detectMath) {
			answer = MathChallenge.solve(text);
			kind = "Math";
		}
		if (answer == null && config.detectReverse) {
			answer = ReverseChallenge.solve(text);
			kind = "Reverse";
		}
		if (answer == null && config.detectUnscramble) {
			answer = UnscrambleChallenge.solve(text);
			kind = "Unscramble";
		}
		if (answer == null && config.detectTimedWord) {
			answer = TimedWordChallenge.solve(text);
			kind = "Word";
		}

		if (answer != null) {
			chat.addClientSystemMessage(
				Component.literal("[ChatMinigameSolver] " + kind + " answer: ")
					.withStyle(ChatFormatting.AQUA)
					.append(Component.literal(answer).withStyle(ChatFormatting.AQUA, ChatFormatting.BOLD))
			);

			if (config.chatAction != Config.ChatAction.SHOW_ONLY) {
				if (config.safeModeEnabled) {
					String finalAnswer = answer;
					Delay.runAfter(safeModeDelayMillis(), () -> applyChatAction(finalAnswer));
				} else {
					applyChatAction(answer);
				}
			}
		}
	}

	private static long safeModeDelayMillis() {
		return ThreadLocalRandom.current().nextLong(1000, 2001);
	}

	private static void applyChatAction(String answer) {
		Minecraft minecraft = Minecraft.getInstance();

		if (Config.get().chatAction == Config.ChatAction.AUTO_SEND) {
			Chat.sendChat(minecraft, answer);
			return;
		}

		Screen current = Chat.getScreen(minecraft);
		if (current == null || current instanceof ChatScreen) {
			Chat.setScreen(minecraft, new ChatScreen(answer, false));
		}
	}
}
