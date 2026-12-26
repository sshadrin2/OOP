package ru.nsu.sshadrin2.expressions;


import java.util.HashMap;
import java.util.Objects;

abstract class Operation extends Expression {
    protected final Expression left;
    protected final Expression right;
    protected final char op;

    Operation(Expression left, Expression right, char op) {
        this.left = left;
        this.right = right;
        this.op = op;
    }

    public float eval(HashMap<String, Integer> interpretation) {
        return switch (op) {
            case '+' -> left.eval(interpretation) + right.eval(interpretation);
            case '-' -> left.eval(interpretation) - right.eval(interpretation);
            case '*' -> left.eval(interpretation) * right.eval(interpretation);
            case '/' -> left.eval(interpretation) / right.eval(interpretation);
            default -> Float.NaN;
        };
    }

    @Override
    public void print() {
        System.out.print('(');
        left.print();
        System.out.print(op);
        right.print();
        System.out.print(')');
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Operation operation = (Operation) o;
        return op == operation.op
                && Objects.equals(left, operation.left)
                && Objects.equals(right, operation.right);
    }

    @Override
    public int hashCode() {
        return Objects.hash(left, right, op);
    }
}
