package ex3;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class ExpressionTest {

	@Test
	public void testConstant() {
		Expression e = new Constant(-43);

		assertEquals(-43, e.evaluate());
	}

	@Test
	public void testAddition() {
		Expression e = new Addition(new Constant(100), new Constant(-100));

		assertEquals(0, e.evaluate());
	}

	@Test
	public void testSubtraction() {
		Expression e = new Subtraction(new Constant(100), new Constant(-100));

		assertEquals(200, e.evaluate());
	}

	@Test
	public void testMultiplication() {
		Expression e = new Multiplication(new Constant(100), new Constant(-100));

		assertEquals(-10000, e.evaluate());
	}

	@Test
	public void testDivision() {
		Expression e = new Division(new Constant(100), new Constant(-100));

		assertEquals(-1, e.evaluate());
	}

	@Test
	public void testComplexExpression() {
		Expression e = new Subtraction(
				new Addition(new Constant(1), new Constant(2)),
				new Division(
						new Multiplication(new Constant(3), new Constant(4)),
						new Constant(5)));

		assertEquals(1, e.evaluate());
	}
}