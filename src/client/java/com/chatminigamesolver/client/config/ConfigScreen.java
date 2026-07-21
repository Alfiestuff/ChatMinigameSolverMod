package com.chatminigamesolver.client.config;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.network.chat.Component;

public class ConfigScreen implements ModMenuApi {
	@Override
	public ConfigScreenFactory<?> getModConfigScreenFactory() {
		return parent -> {
			Config config = Config.get();

			ConfigBuilder builder = ConfigBuilder.create()
				.setParentScreen(parent)
				.setTitle(Component.literal("ChatMinigameSolver"))
				.setSavingRunnable(config::save);

			ConfigEntryBuilder entry = builder.entryBuilder();
			ConfigCategory general = builder.getOrCreateCategory(Component.literal("General"));

			general.addEntry(
				entry.startBooleanToggle(Component.literal("Enable puzzle auto-detect"), config.autoDetectEnabled)
					.setDefaultValue(true)
					.setTooltip(Component.literal(
						"Watches chat for timed-word, math, unscramble, and reverse challenges and shows the "
							+ "answer as a local chat line."
					))
					.setSaveConsumer(value -> config.autoDetectEnabled = value)
					.build()
			);

			general.addEntry(
				entry.startBooleanToggle(Component.literal("Type answer into chat box"), config.autoFillChatInput)
					.setDefaultValue(true)
					.setTooltip(Component.literal(
						"Also types the solved answer into the chat input box, ready to send. You still have "
							+ "to press Enter yourself, unless \"Auto-send answer\" below is also enabled."
					))
					.setSaveConsumer(value -> config.autoFillChatInput = value)
					.build()
			);

			general.addEntry(
				entry.startBooleanToggle(Component.literal("Auto-send answer (presses Enter for you)"), config.autoSendChatInput)
					.setDefaultValue(false)
					.setTooltip(Component.literal(
						"Sends the solved answer to chat automatically instead of waiting for you to press "
							+ "Enter. Some servers treat automated chat input as a bannable macro/bot offense, "
							+ "so only enable this where that's allowed."
					))
					.setSaveConsumer(value -> config.autoSendChatInput = value)
					.build()
			);

			general.addEntry(
				entry.startBooleanToggle(Component.literal("Safe mode (randomized delay)"), config.safeModeEnabled)
					.setDefaultValue(false)
					.setTooltip(Component.literal(
						"Waits a random 1-2 second delay (down to the millisecond) before typing the answer "
							+ "into the chat box, instead of doing it instantly. Only matters if \"Type answer "
							+ "into chat box\" is also on."
					))
					.setSaveConsumer(value -> config.safeModeEnabled = value)
					.build()
			);

			general.addEntry(
				entry.startBooleanToggle(Component.literal("Secure server messages only"), config.secureServerMessagesOnly)
					.setDefaultValue(true)
					.setTooltip(Component.literal(
						"Only react to messages Minecraft marks as coming from the server itself, so another "
							+ "player can't fake a challenge to trigger a false answer."
					))
					.setSaveConsumer(value -> config.secureServerMessagesOnly = value)
					.build()
			);

			general.addEntry(
				entry.startBooleanToggle(Component.literal("Detect timed word challenges"), config.detectTimedWord)
					.setDefaultValue(true)
					.setSaveConsumer(value -> config.detectTimedWord = value)
					.build()
			);

			general.addEntry(
				entry.startBooleanToggle(Component.literal("Detect math challenges"), config.detectMath)
					.setDefaultValue(true)
					.setSaveConsumer(value -> config.detectMath = value)
					.build()
			);

			general.addEntry(
				entry.startBooleanToggle(Component.literal("Detect unscramble challenges"), config.detectUnscramble)
					.setDefaultValue(true)
					.setSaveConsumer(value -> config.detectUnscramble = value)
					.build()
			);

			general.addEntry(
				entry.startBooleanToggle(Component.literal("Detect reverse-word challenges"), config.detectReverse)
					.setDefaultValue(true)
					.setSaveConsumer(value -> config.detectReverse = value)
					.build()
			);

			return builder.build();
		};
	}
}
