package ex3;

public class Multiplication extends BinaryExpression {
    public Multiplication(Expression left, Expression right) {
        super(left, right);
    }

    @Override
    protected int apply(int leftValue, int rightValue) {
        return leftValue * rightValue;
    }
}