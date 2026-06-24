import com.utils.StringUtils;

import java.util.ArrayList;
import java.util.List;

public class TestPalindrome {

	static boolean palindromeRearranging(String inputString) {

		List<String> result = printAllKLengthRec(inputString.toCharArray(), "", inputString.length(),
				inputString.length());

		for (String s : result) {
			if (StringUtils.isPalindrome(s)) {
				return true;
			}
		}

		return false;
	}

	static List<String> myMNap = new ArrayList<String>();

	static List<String> printAllKLengthRec(char[] set, String prefix, int n, int k) {

		if (k == 0) {
			myMNap.add(prefix);
			return myMNap;
		}

		for (int i = 0; i < n; ++i) {
			String newPrefix = prefix + set[i];
			printAllKLengthRec(set, newPrefix, n, k - 1);
		}

		return myMNap;
	}

	public static void main(String[] args) {
		System.out.println(palindromeRearranging("aabb"));
	}
}
