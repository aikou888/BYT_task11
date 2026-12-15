package ex3;

import java.util.Objects;

public abstract class BinaryExpression implements Expression {
    protected final Expression left;
    protected final Expression right;

    protected BinaryExpression(Expression left, Expression right) {
        this.left = Objects.requireNonNull(left, "Left operand must not be null");
        this.right = Objects.requireNonNull(right, "Right operand must not be null");
    }

    @Override
    public final int evaluate() {
        return apply(left.evaluate(), right.evaluate());
    }

    protected abstract int apply(int leftValue, int rightValue);
}