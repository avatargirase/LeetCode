//This is 4th change by forked user

public class SimpleTest {

	static int arrayMaximalAdjacentDifference(int[] inputArray) {

		int max = Integer.MIN_VALUE;

		for (int i = 0; i < inputArray.length - 1; i++) {
			max = Math.max(max, Math.abs(inputArray[i] - inputArray[i + 1]));
		}

		return max;
	}

	static boolean isIPv4Address(String inputString) {

		if (inputString == null || inputString.isEmpty()) {
			return false;
		}

		String[] numbers = inputString.split("\\.");

		if (numbers.length != 4) {
			return false;
		}

		for (String s : numbers) {
			if (s.isEmpty()) {
				return false;
			}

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
