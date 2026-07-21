package com.chatminigamesolver.client.puzzle;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class UnscrambleChallenge {
	private static final Pattern SCRAMBLE = Pattern.compile(
		"(?i)\\b(?:unscramble|anagram|scrambled)\\b.*?[:\\-]?\\s*[\"'`]?([a-zA-Z]{3,12})[\"'`]?[.!?]?\\s*$"
	);

	private UnscrambleChallenge() {
	}

	public static String solve(String text) {
		Matcher matcher = SCRAMBLE.matcher(text.strip());
		if (!matcher.find()) {
			return null;
		}

		List<String> candidates = Dictionary.anagramsOf(matcher.group(1));
		if (candidates.isEmpty()) {
			return null;
		}
		if (candidates.size() == 1) {
			return candidates.get(0);
		}

		int limit = Math.min(candidates.size(), 3);
		return String.join(" / ", candidates.subList(0, limit));
	}
}
