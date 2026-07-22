package com.chatminigamesolver.client.puzzle;

final class Calculator {
	private final String text;
	private int pos;

	private Calculator(String text) {
		this.text = text;
	}

	static double evaluate(String expression) {
		Calculator evaluator = new Calculator(expression);
		double result = evaluator.parseExpression();
		evaluator.skipWhitespace();
		if (evaluator.pos != expression.length()) {
			throw new IllegalArgumentException("Unexpected trailing input: " + expression.substring(evaluator.pos));
		}
		return result;
	}

	private double parseExpression() {
		double value = parseTerm();
		while (true) {
			skipWhitespace();
			if (peek('+')) {
				pos++;
				value += parseTerm();
			} else if (peek('-')) {
				pos++;
				value -= parseTerm();
			} else {
				return value;
			}
		}
	}

	private double parseTerm() {
		double value = parseFactor();
		while (true) {
			skipWhitespace();
			if (peek('*')) {
				pos++;
				value *= parseFactor();
			} else if (peek('/')) {
				pos++;
				double divisor = parseFactor();
				if (divisor == 0) {
					throw new ArithmeticException("Division by zero");
				}
				value /= divisor;
			} else {
				return value;
			}
		}
	}

	private double parseFactor() {
		skipWhitespace();
		if (peek('-')) {
			pos++;
			return -parseFactor();
		}
		if (peek('+')) {
			pos++;
			return parseFactor();
		}
		if (peek('(')) {
			pos++;
			double value = parseExpression();
			skipWhitespace();
			if (!peek(')')) {
				throw new IllegalArgumentException("Missing closing parenthesis");
			}
			pos++;
			return value;
		}
		return parseNumber();
	}

	private double parseNumber() {
		skipWhitespace();
		int start = pos;
		while (pos < text.length() && (Character.isDigit(text.charAt(pos)) || text.charAt(pos) == '.')) {
			pos++;
		}
		if (start == pos) {
			throw new IllegalArgumentException("Expected number at position " + pos);
		}
		return Double.parseDouble(text.substring(start, pos));
	}

	private void skipWhitespace() {
		while (pos < text.length() && Character.isWhitespace(text.charAt(pos))) {
			pos++;
		}
	}

	private boolean peek(char c) {
		return pos < text.length() && text.charAt(pos) == c;
	}
}
