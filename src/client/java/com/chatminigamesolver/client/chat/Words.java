package com.chatminigamesolver.client.chat;

import net.minecraft.util.FormattedCharSequence;

public final class Words {
	private Words() {
	}

	public static String plain(FormattedCharSequence sequence) {
		StringBuilder builder = new StringBuilder();
		sequence.accept((index, style, codepoint) -> {
			builder.appendCodePoint(codepoint);
			return true;
		});
		return builder.toString();
	}

	public static String wordAt(String text, int index) {
		int start = wordBoundary(text, -1, index);
		int end = wordBoundary(text, 1, index);
		return start < end ? text.substring(start, end).trim() : "";
	}

	private static int wordBoundary(String text, int dir, int from) {
		int result = from;
		if (dir > 0) {
			result = text.indexOf(' ', result);
			if (result == -1) {
				result = text.length();
			}
		} else {
			while (result > 0 && text.charAt(result - 1) == ' ') {
				result--;
			}

			while (result > 0 && text.charAt(result - 1) != ' ') {
				result--;
			}
		}

		return result;
	}
}
