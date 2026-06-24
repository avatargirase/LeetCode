import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TestPalindromeTest {

    @BeforeEach
    void setUp() {
        // Reset the static list before each test since it accumulates across calls
        TestPalindrome.myMNap.clear();
    }

    // ---- isPalindrome tests ----

    @Test
    void isPalindrome_singleChar_returnsTrue() {
        assertTrue(TestPalindrome.isPalindrome("a"));
    }

    @Test
    void isPalindrome_emptyString_returnsTrue() {
        assertTrue(TestPalindrome.isPalindrome(""));
    }

    @Test
    void isPalindrome_aba_returnsTrue() {
        assertTrue(TestPalindrome.isPalindrome("aba"));
    }

    @Test
    void isPalindrome_abba_returnsTrue() {
        assertTrue(TestPalindrome.isPalindrome("abba"));
    }

    @Test
    void isPalindrome_abc_returnsFalse() {
        assertFalse(TestPalindrome.isPalindrome("abc"));
    }

    // ---- palindromeRearranging tests ----

    @Test
    void palindromeRearranging_aabb_returnsTrue() {
        assertTrue(TestPalindrome.palindromeRearranging("aabb"));
    }

    @Test
    void palindromeRearranging_singleChar_returnsTrue() {
        assertTrue(TestPalindrome.palindromeRearranging("a"));
    }

    @Test
    void palindromeRearranging_ab_returnsTrue() {
        // Generates all k-length strings from charset with repetition;
        // "aa" is among them and is a palindrome
        assertTrue(TestPalindrome.palindromeRearranging("ab"));
    }

    @Test
    void palindromeRearranging_abc_returnsTrue() {
        // "aaa", "aba", etc. are generated and are palindromes
        assertTrue(TestPalindrome.palindromeRearranging("abc"));
    }
}
