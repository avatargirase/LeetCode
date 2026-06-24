package com.utils;

/**
 * Shared string utility methods for common LeetCode patterns.
 */
public class StringUtils {

    private StringUtils() {
        // Utility class, no instantiation
    }

    /**
     * Checks if a given string is a palindrome.
     */
    public static boolean isPalindrome(String word) {
        if (word == null || word.isEmpty()) {
            return true;
        }
        int left = 0;
        int right = word.length() - 1;
        while (left < right) {
            if (word.charAt(left) != word.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    /**
     * Reverses a string.
     */
    public static String reverse(String word) {
        if (word == null) {
            return null;
        }
        return new StringBuilder(word).reverse().toString();
    }
}
