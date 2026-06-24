import com.utils.ArrayUtils;

public class SimpleTest {

	static int arrayMaximalAdjacentDifference(int[] inputArray) {
		return ArrayUtils.maxAdjacentDifference(inputArray);
	}

	static boolean isIPv4Address(String inputString) {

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
			} catch (Exception ex) {
				return false;
			}
		}
		return true;
	}

	public static void main(String[] args) {

		System.out.println(arrayMaximalAdjacentDifference(new int[] { 10, 11, 13 }));

		System.out.println(isIPv4Address("1.1.1.1"));
	}

}
