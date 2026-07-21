package com.chatminigamesolver.client.puzzle;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class MathChallenge {
	private static final Pattern CUE = Pattern.compile("(?i)\\b(solve|math|calculate|calc|equals?)\\b|[=?]");
	private static final Pattern EXPRESSION = Pattern.compile("-?\\d+(?:\\.\\d+)?\\s*(?:[-+*x×÷/]\\s*-?\\d+(?:\\.\\d+)?\\s*)+");

	private MathChallenge() {
	}

	public static String solve(String text) {
		if (!CUE.matcher(text).find()) {
			return null;
		}

		Matcher matcher = EXPRESSION.matcher(text);
		if (!matcher.find()) {
			return null;
		}

		String expression = matcher.group().replace('x', '*').replace('X', '*').replace('×', '*').replace('÷', '/');

		try {
			double result = Calculator.evaluate(expression);
			if (Double.isNaN(result) || Double.isInfinite(result)) {
				return null;
			}
			if (result == Math.rint(result) && Math.abs(result) < 1.0e15) {
				return Long.toString((long) result);
			}
			return String.valueOf(result);
		} catch (RuntimeException e) {
			return null;
		}
	}
}
