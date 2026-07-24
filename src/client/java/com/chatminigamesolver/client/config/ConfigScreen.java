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
						"Watches chat for timed-word, math, unscramble, and reverse challenges and posts the answer locally."
					))
					.setSaveConsumer(value -> config.autoDetectEnabled = value)
					.build()
			);

			general.addEntry(
				entry.startBooleanToggle(Component.literal("Secure server messages only"), config.secureServerMessagesOnly)
					.setDefaultValue(true)
					.setTooltip(Component.literal(
						"Ignore chat messages unless Minecraft marks them as server-sent, so a player can't spoof a challenge."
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
						"Show only posts the answer locally. Type into chat box fills your input but waits for Enter. "
							+ "Auto-send sends it immediately — some servers ban automated chat, so use with care."
					))
					.setSaveConsumer(value -> config.chatAction = value)
					.build()
			);

			general.addEntry(
				entry.startBooleanToggle(Component.literal("Safe mode (randomized delay)"), config.safeModeEnabled)
					.setDefaultValue(false)
					.setTooltip(Component.literal(
						"Adds a random 1-2s delay before acting on the answer. No effect when the action above is Show only."
					))
					.setSaveConsumer(value -> config.safeModeEnabled = value)
					.build()
			);

			return builder.build();
		};
	}
}
