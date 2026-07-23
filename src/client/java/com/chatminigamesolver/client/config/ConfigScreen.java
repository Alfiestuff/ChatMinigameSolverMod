package com.chatminigamesolver.client.config;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import java.util.List;
import me.shedaniel.clothconfig2.api.AbstractConfigListEntry;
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
				entry.startBooleanToggle(Component.literal("Secure server messages only"), config.secureServerMessagesOnly)
					.setDefaultValue(true)
					.setTooltip(Component.literal(
						"Only react to messages Minecraft marks as coming from the server itself, so another "
							+ "player can't fake a challenge to trigger a false answer."
					))
					.setSaveConsumer(value -> config.secureServerMessagesOnly = value)
					.build()
			);

			List<AbstractConfigListEntry> puzzleTypeEntries = List.of(
				entry.startBooleanToggle(Component.literal("Detect timed word challenges"), config.detectTimedWord)
					.setDefaultValue(true)
					.setSaveConsumer(value -> config.detectTimedWord = value)
					.build(),
				entry.startBooleanToggle(Component.literal("Detect math challenges"), config.detectMath)
					.setDefaultValue(true)
					.setSaveConsumer(value -> config.detectMath = value)
					.build(),
				entry.startBooleanToggle(Component.literal("Detect unscramble challenges"), config.detectUnscramble)
					.setDefaultValue(true)
					.setSaveConsumer(value -> config.detectUnscramble = value)
					.build(),
				entry.startBooleanToggle(Component.literal("Detect reverse-word challenges"), config.detectReverse)
					.setDefaultValue(true)
					.setSaveConsumer(value -> config.detectReverse = value)
					.build()
			);

			general.addEntry(
				entry.startSubCategory(Component.literal("Puzzle types"), puzzleTypeEntries)
					.setExpanded(false)
					.setTooltip(Component.literal("Toggle which challenge types to auto-detect and solve."))
					.build()
			);

			general.addEntry(
				entry.startEnumSelector(Component.literal("Chat answer action"), Config.ChatAction.class, config.chatAction)
					.setDefaultValue(Config.ChatAction.TYPE_INTO_BOX)
					.setEnumNameProvider(value -> switch ((Config.ChatAction) value) {
						case SHOW_ONLY -> Component.literal("Show only");
						case TYPE_INTO_BOX -> Component.literal("Type into chat box");
						case AUTO_SEND -> Component.literal("Auto-send");
					})
					.setTooltip(Component.literal(
						"Show only: just posts the answer as a local chat line. Type into chat box: also types "
							+ "it into your chat input, ready to send — you still press Enter yourself. "
							+ "Auto-send: sends it straight to the server for you. Some servers treat automated "
							+ "chat input as a bannable macro/bot offense, so only use auto-send where that's "
							+ "allowed."
					))
					.setSaveConsumer(value -> config.chatAction = value)
					.build()
			);

			general.addEntry(
				entry.startBooleanToggle(Component.literal("Safe mode (randomized delay)"), config.safeModeEnabled)
					.setDefaultValue(false)
					.setTooltip(Component.literal(
						"Waits a random 1-2 second delay (down to the millisecond) before acting on the answer, "
							+ "instead of doing it instantly. Only matters if \"Chat answer action\" above isn't "
							+ "set to \"Show only\"."
					))
					.setSaveConsumer(value -> config.safeModeEnabled = value)
					.build()
			);

			return builder.build();
		};
	}
}
