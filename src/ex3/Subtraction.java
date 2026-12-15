package ex3;

public class Subtraction extends BinaryExpression {
    public Subtraction(Expression left, Expression right) {
        super(left, right);
    }

    @Override
    protected int apply(int leftValue, int rightValue) {
        return leftValue - rightValue;
    }
}