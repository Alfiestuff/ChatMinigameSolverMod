package com.chatminigamesolver.client.puzzle;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

final class Dictionary {
	private static final Logger LOGGER = LoggerFactory.getLogger("chatminigamesolver/dictionary");
	private static Map<String, List<String>> bySignature;

	private Dictionary() {
	}

	static List<String> anagramsOf(String letters) {
		return byLetterSignature().getOrDefault(signature(letters), List.of());
	}

	private static synchronized Map<String, List<String>> byLetterSignature() {
		if (bySignature == null) {
			bySignature = load();
		}
		return bySignature;
	}

	private static Map<String, List<String>> load() {
		Map<String, List<String>> map = new HashMap<>();
		try (InputStream stream = Dictionary.class.getResourceAsStream("/chatminigamesolver/wordlist.txt")) {
			if (stream == null) {
				LOGGER.warn("chatminigamesolver/wordlist.txt missing from classpath; unscramble detection disabled");
				return map;
			}
			try (BufferedReader reader = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8))) {
				String line;
				while ((line = reader.readLine()) != null) {
					String word = line.strip();
					if (!word.isEmpty()) {
						map.computeIfAbsent(signature(word), key -> new ArrayList<>()).add(word);
					}
				}
			}
		} catch (IOException e) {
			LOGGER.warn("Failed to load chatminigamesolver/wordlist.txt", e);
		}
		return map;
	}

	private static String signature(String word) {
		char[] chars = word.toLowerCase().toCharArray();
		Arrays.sort(chars);
		return new String(chars);
	}
}
