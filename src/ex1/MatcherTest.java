package ex1;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class MatcherTest {

	@Test
	public void testMatch() {
		Matcher matcher = new Matcher();

		int[] expected = new int[] { 20, 45, 70, 88 };
		int clipLimit = 90;
		int delta = 4;

		int[] actual = new int[] { 22, 49, 66, 105 };

		assertTrue(matcher.match(expected, actual, clipLimit, delta));
		assertEquals(105, actual[3]);

		actual = new int[] { 20, 52, 70, 88 };
		assertFalse(matcher.match(expected, actual, clipLimit, delta));

		actual = new int[] { 20, 45, 70 };
		assertFalse(matcher.match(expected, actual, clipLimit, delta));
	}
}