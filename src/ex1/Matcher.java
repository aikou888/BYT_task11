package ex1;

public class Matcher {
	public boolean match(int[] expected, int[] actual, int clipLimit, int delta) {
		if (actual.length != expected.length) {
			return false;
		}

		return isWithinDelta(expected, actual, clipLimit, delta);
	}

	private boolean isWithinDelta(int[] expected, int[] actual, int clipLimit, int delta) {
		for (int i=0; i<actual.length;i++) {
			int clippedVal = clipping(actual[i],clipLimit);
			if (Math.abs(expected[i]-clippedVal)>delta) {
				return false;
			}
		}

		return true;
	}

	private int clipping(int value, int clipLimit) {
		return Math.min(value, clipLimit);
	}
}