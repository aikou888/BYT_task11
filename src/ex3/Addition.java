package ex3;

public class Addition extends BinaryExpression {
    public Addition(Expression left, Expression right) {
        super(left, right);
    }

    @Override
    protected int apply(int leftValue, int rightValue) {
        return leftValue + rightValue;
    }
}