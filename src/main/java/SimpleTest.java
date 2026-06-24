//This is 4th change by forked user
import java.util.Arrays;

public class SimpleTest {

	static int arrayMaximalAdjacentDifference(int[] inputArray) {
		if (inputArray == null) {
			throw new IllegalArgumentException("inputArray must not be null");
		}
		if (inputArray.length < 2) {
			throw new IllegalArgumentException("inputArray must contain at least 2 elements");
		}

		int max = Integer.MIN_VALUE;

		for (int i = 0; i < inputArray.length - 1; i++) {
			max = Math.max(max, Math.abs(inputArray[i] - inputArray[i + 1]));
		}

		return max;
	}

	static boolean isIPv4Address(String inputString) {
		if (inputString == null || inputString.isEmpty()) {
			throw new IllegalArgumentException("inputString must not be null or empty");
		}

		String[] numbers = inputString.split("\\.");

		if (numbers.length != 4) {
			return false;
		}

		for (String s : numbers) {
			try {
				int val = Integer.parseInt(s);
				if (val < 0 || val > 255) {
					return false;
				}
			} catch (NumberFormatException ex) {
				return false;
			}
		}
		return true;
	}

	public static void main(String[] args) {

		arrayMaximalAdjacentDifference(new int[] { 10, 11, 13 });

		isIPv4Address("1");
	}

}
