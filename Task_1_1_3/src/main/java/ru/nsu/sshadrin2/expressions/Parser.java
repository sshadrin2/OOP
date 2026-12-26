package ru.nsu.sshadrin2.expressions;


/**
 * Arithmetical expression parser.
 * Transforms input string into Expression object.
 */
public class Parser {
    private final String input;
    private int pos;

    private Parser(String input) {
        this.input = input;
        this.pos = 0;
    }

    /**
     * Parses an arithmetical expression.
     *
     * @param input string with arithmetical expression
     * @return Expression type object
     */
    public static Expression parse(String input) {
        if (input == null) {
            throw new ParseException("Input cannot be null");
        }
        Parser parser = new Parser(input);
        Expression expr = parser.parseExpression();
        parser.skipWhitespace();

        if (parser.pos != input.length()) {
            throw new ParseException("Unexpected token '"
                    + input.charAt(parser.pos) + "'", parser.pos);
        }

        return expr;
    }

    private Expression parseExpression() {
        Expression left = parseMonome();

        while (true) {
            skipWhitespace();
            if (pos < input.length() && (input.charAt(pos) == '+' || input.charAt(pos) == '-')) {
                char op = input.charAt(pos);
                pos++;
                Expression right = parseMonome();
                left = (op == '+') ? new Add(left, right) : new Sub(left, right);
            } else {
                break;
            }
        }

        return left;
    }

    private Expression parseMonome() {
        Expression left = parseAtom();

        while (true) {
            skipWhitespace();
            if (pos < input.length() && (input.charAt(pos) == '*' || input.charAt(pos) == '/')) {
                char op = input.charAt(pos);
                pos++;
                Expression right = parseAtom();
                left = (op == '*') ? new Mul(left, right) : new Div(left, right);
            } else {
                break;
            }
        }

        return left;
    }

    private Expression parseAtom() {
        skipWhitespace();

        if (pos >= input.length()) {
            throw new ParseException("Unexpected end of input");
        }

        char c = input.charAt(pos);

        if (c == '(') {
            pos++;
            final Expression expr = parseExpression();
            skipWhitespace();

            if (pos >= input.length() || input.charAt(pos) != ')') {
                throw new ParseException("Expected closing bracket", pos);
            }
            pos++;
            return expr;
        }

        if (Character.isDigit(c)) {
            int start = pos;
            while (pos < input.length() && Character.isDigit(input.charAt(pos))) {
                pos++;
            }
            int value = Integer.parseInt(input.substring(start, pos));
            return new Number(value);
        }

        if (Character.isLetter(c)) {
            int start = pos;
            while (pos < input.length() && Character.isLetterOrDigit(input.charAt(pos))) {
                pos++;
            }
            String name = input.substring(start, pos);
            return new Variable(name);
        }

        throw new ParseException("Expected number, variable, or '('", pos);
    }

    private void skipWhitespace() {
        while (pos < input.length() && Character.isWhitespace(input.charAt(pos))) {
            pos++;
        }
    }

    /**
     * Parsing exception class.
     */
    public static class ParseException extends RuntimeException {
        public ParseException(String message) {
            super(message);
        }

        public ParseException(String message, int pos) {
            super(message + " at position " + pos);
        }
    }
}