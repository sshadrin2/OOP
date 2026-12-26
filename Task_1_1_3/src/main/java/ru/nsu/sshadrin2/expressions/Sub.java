package ru.nsu.sshadrin2.expressions;

/**
 * Substraction operation class.
 */
public class Sub extends Operation {

    /**
     * Creates substraction of two expressions.
     *
     * @param left left expression
     * @param right right expression
     */
    public Sub(Expression left, Expression right) {
        super(left, right, '-');
    }

    @Override
    public Expression derivative(String var) {
        Expression deLeft = left.derivative(var);
        Expression deRight = right.derivative(var);
        return new Sub(deLeft, deRight);
    }

    @Override
    public Expression simplify() {
        Expression sLeft = left.simplify();
        Expression sRight = right.simplify();

        // Rule D
        if (sLeft.equals(sRight)) {
            return new Number(0);
        }

        // Rule A
        if (sLeft instanceof Number n1 && sRight instanceof Number n2) {
            return new Number(n1.getValue() - n2.getValue());
        }

        return new Sub(sLeft, sRight);
    }
}
