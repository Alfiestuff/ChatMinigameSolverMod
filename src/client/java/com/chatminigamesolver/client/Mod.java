package com.chatminigamesolver.client;

import com.chatminigamesolver.client.util.Delay;
import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Mod implements ClientModInitializer {
	public static final String MOD_ID = "chatminigamesolver";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitializeClient() {
		Delay.register();
		LOGGER.info("ChatMinigameSolver loaded: click a chat message to copy it into your chat box.");
	}
}
