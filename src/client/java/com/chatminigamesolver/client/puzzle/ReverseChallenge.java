package com.chatminigamesolver.client.puzzle;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class ReverseChallenge {
	private static final Pattern REVERSE = Pattern.compile(
		"(?i)revers(?:e|ed)\\b.*?[:\\-]\\s*[\"'`]?([a-zA-Z]{2,})[\"'`]?[.!?]?\\s*$"
	);

	private ReverseChallenge() {
	}

	public static String solve(String text) {
		Matcher matcher = REVERSE.matcher(text.strip());
		if (!matcher.find()) {
			return null;
		}
		return new StringBuilder(matcher.group(1).toLowerCase()).reverse().toString();
	}
}
