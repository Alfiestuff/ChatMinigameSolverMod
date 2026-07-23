package com.chatminigamesolver.client.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Config {
	private static final Logger LOGGER = LoggerFactory.getLogger("chatminigamesolver/config");
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
	private static final Path PATH = FabricLoader.getInstance().getConfigDir().resolve("chatminigamesolver.json");

	private static Config instance;

	public boolean autoDetectEnabled = true;

	public boolean secureServerMessagesOnly = true;

	public boolean detectTimedWord = true;
	public boolean detectMath = true;
	public boolean detectUnscramble = true;
	public boolean detectReverse = true;

	public enum ChatAction {
		SHOW_ONLY,
		TYPE_INTO_BOX,
		AUTO_SEND
	}

	public ChatAction chatAction = ChatAction.TYPE_INTO_BOX;

	public boolean safeModeEnabled = false;

	public static Config get() {
		if (instance == null) {
			instance = load();
		}
		return instance;
	}

	private static Config load() {
		if (Files.exists(PATH)) {
			try {
				Config loaded = GSON.fromJson(Files.readString(PATH), Config.class);
				if (loaded != null) {
					return loaded;
				}
			} catch (IOException e) {
				LOGGER.warn("Failed to read {}, falling back to defaults", PATH, e);
			}
		}
		return new Config();
	}

	public void save() {
		try {
			Files.createDirectories(PATH.getParent());
			Files.writeString(PATH, GSON.toJson(this));
		} catch (IOException e) {
			LOGGER.warn("Failed to write {}", PATH, e);
		}
	}
}
