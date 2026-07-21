package com.puzzleassist.client;

import com.puzzleassist.client.util.Delay;
import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Mod implements ClientModInitializer {
	public static final String MOD_ID = "puzzleassist";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitializeClient() {
		Delay.register();
		LOGGER.info("PuzzleAssist loaded: click a chat message to copy it into your chat box.");
	}
}
