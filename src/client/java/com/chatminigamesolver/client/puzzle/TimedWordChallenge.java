package com.chatminigamesolver.client.puzzle;

import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class TimedWordChallenge {
	private static final Pattern QUOTED = Pattern.compile("[\"'`]([A-Za-z]{2,})[\"'`]");
	private static final Pattern CONTEXT = Pattern.compile(
		"(?i)\\d+\\s*seconds?\\b|\\bfirst\\s+(?:one\\s+)?to\\b|\\b(?:type|say)\\s+(?:the\\s+)?word\\b"
	);
	private static final Pattern CUE = Pattern.compile("(?i)\\b(?:type|say)\\b");
	private static final Pattern WORD = Pattern.compile("[A-Za-z]{2,}");
	private static final Set<String> FILLER = Set.of(
		"the", "in", "chat", "this", "that", "it", "word", "now", "to", "a", "an", "before",
		"first", "quick", "fast", "you", "have", "seconds", "second", "win", "wins", "get", "out",
		"is", "was", "will", "one"
	);

	private TimedWordChallenge() {
	}

	public static String solve(String text) {
		Matcher quoted = QUOTED.matcher(text);
		if (quoted.find()) {
			return quoted.group(1);
		}

		if (!CONTEXT.matcher(text).find()) {
			return null;
		}

		Matcher cue = CUE.matcher(text);
		if (!cue.find()) {
			return null;
		}

		Matcher word = WORD.matcher(text);
		word.region(cue.end(), text.length());
		while (word.find()) {
			String candidate = word.group();
			if (!FILLER.contains(candidate.toLowerCase())) {
				return candidate;
			}
		}
		return null;
	}
}
