package ru.nsu.sshadrin2.expressions;

import java.util.HashMap;
import java.util.Objects;

/**
 * Constant number expression.
 */
public class Number extends Expression {

    private final float value;

    /**
     * Creates constant number expression.
     *
     * @param value value of a number
     */
    public Number(float value) {
        this.value = value;
    }

    /**
     * Get value of a number expression.
     *
     * @return value
     */
    public float getValue() {
        return value;
    }

    @Override
    public float eval(HashMap<String, Integer> interpretation) {
        return value;
    }

    @Override
    public void print() {
        System.out.print(value);
    }

    @Override
    public Expression derivative(String var) {
        return new Number(0);
    }

    @Override
    public Expression simplify() {
        return new Number(value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Number number)) {
            return false;
        }
        return value == number.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
