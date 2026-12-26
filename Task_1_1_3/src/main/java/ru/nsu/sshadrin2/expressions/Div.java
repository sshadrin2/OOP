package ru.nsu.sshadrin2.expressions;

/**
 * Division operation class.
 */
public class Div extends Operation {

    /**
     * Creates division of two expressions.
     *
     * @param left expression in the numerator
     * @param right expression in the denominator
     */
    public Div(Expression left, Expression right) {
        super(left, right, '/');
    }

    @Override
    public Expression derivative(String var) {
        Expression deLeft = left.derivative(var);
        Expression deRight = right.derivative(var);

        Expression monomeLeft = new Mul(deLeft, right);
        Expression monomeRight = new Mul(left, deRight);

        Expression numerator = new Sub(monomeLeft, monomeRight);
        Expression denominator = new Mul(right, right);

        return new Div(numerator, denominator);
    }

    @Override
    public Expression simplify() {
        Expression expressionLeft = left.simplify();
        Expression expressionRight = right.simplify();

        // Rule A
        if (expressionLeft instanceof Number n1 && expressionRight instanceof Number n2) {
            return new Number(n1.getValue() / n2.getValue());
        }

        return new Div(expressionLeft, expressionRight);
    }
}
