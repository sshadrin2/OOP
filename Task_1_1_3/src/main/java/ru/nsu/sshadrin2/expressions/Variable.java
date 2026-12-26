package ru.nsu.sshadrin2.expressions;

import java.util.HashMap;
import java.util.Objects;

/**
 * Single variable expression.
 */
public class Variable extends Expression {

    private final String name;

    /**
     * Creates variable with given name.
     *
     * @param name name of a variable.
     */
    public Variable(String name) {
        this.name = name;
    }

    @Override
    public float eval(HashMap<String, Integer> interpretation) {
        if (interpretation.containsKey(name)) {
            return interpretation.get(name).floatValue();
        }
        return Float.NaN;
    }

    @Override
    public void print() {
        System.out.print(name);
    }

    @Override
    public Expression derivative(String var) {
        Expression de;
        if (name.equals(var)) {
            de = new Number(1);
        } else {
            de = new Number(0);
        }

        return de;
    }

    @Override
    public Expression simplify() {
        return new Variable(name);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Variable variable)) {
            return false;
        }
        return Objects.equals(name, variable.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}
