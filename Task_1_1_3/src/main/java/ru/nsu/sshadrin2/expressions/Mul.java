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
        Expression sLeft = left.simplify();
        Expression sRight = right.simplify();

        // Rule A
        if (sLeft instanceof Number n1 && sRight instanceof Number n2) {
            return new Number(n1.getValue() * n2.getValue());
        }

        // Rule B
        if ((sLeft instanceof Number n1 && n1.getValue() == 0)
                || (sRight instanceof Number n2 && n2.getValue() == 0)) {
            return new Number(0);
        }

        // Rule C
        if (sLeft instanceof Number n1 && n1.getValue() == 1) {
            return sRight;
        }

        // Rule C
        if (sRight instanceof Number n2 && n2.getValue() == 1) {
            return sLeft;
        }

        return new Mul(sLeft, sRight);
    }
}
