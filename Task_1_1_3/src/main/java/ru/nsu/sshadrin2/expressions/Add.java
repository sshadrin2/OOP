package ru.nsu.sshadrin2.expressions;


/**
 * Addition operation class.
 */
public class Add extends Operation {

    /**
     * Creates addition of two expressions.
     *
     * @param left left expression
     * @param right right expression
     */
    public Add(Expression left, Expression right) {
        super(left, right, '+');
    }

    @Override
    public Expression derivative(String var) {
        Expression deLeft = left.derivative(var);
        Expression deRight = right.derivative(var);

        return new Add(deLeft, deRight);
    }

    @Override
    public Expression simplify() {
        Expression sLeft = left.simplify();
        Expression sRight = right.simplify();

        // Rule A
        if (sLeft instanceof Number n1 && sRight instanceof Number n2) {
            return new Number(n1.getValue() + n2.getValue());
        }
        return new Add(sLeft, sRight);
    }
}
