package ru.nsu.sshadrin2.expressions;

/**
 * Multiplication operation class.
 */
public class Mul extends Operation {

    /**
     * Creates multiplication of two expressions.
     *
     * @param left left expression
     * @param right right expression
     */
    public Mul(Expression left, Expression right) {
        super(left, right, '*');
    }

    @Override
    public Expression derivative(String var) {
        Expression deLeft = left.derivative(var);
        Expression deRight = right.derivative(var);

        Expression monomeLeft = new Mul(deLeft, right);
        Expression monomeRight = new Mul(left, deRight);

        return new Add(monomeLeft, monomeRight);
    }

    @Override
    public Expression simplify() {
        Expression expressionLeft = left.simplify();
        Expression expressionRight = right.simplify();

        // Rule A
        if (expressionLeft instanceof Number n1 && expressionRight instanceof Number n2) {
            return new Number(n1.getValue() * n2.getValue());
        }

        // Rule B
        if ((expressionLeft instanceof Number n1 && n1.getValue() == 0)
                || (expressionRight instanceof Number n2 && n2.getValue() == 0)) {
            return new Number(0);
        }

        // Rule C
        if (expressionLeft instanceof Number n1 && n1.getValue() == 1) {
            return expressionRight;
        }

        // Rule C
        if (expressionRight instanceof Number n2 && n2.getValue() == 1) {
            return expressionLeft;
        }

        return new Mul(expressionLeft, expressionRight);
    }
}
