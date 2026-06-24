import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SimpleTestTest {

    // ---- arrayMaximalAdjacentDifference tests ----

    @Test
    void maxAdjacentDiff_basicArray() {
        // |10-11|=1, |11-13|=2 -> max is 2
        assertEquals(2, SimpleTest.arrayMaximalAdjacentDifference(new int[]{10, 11, 13}));
    }

    @Test
    void maxAdjacentDiff_sameElements() {
        assertEquals(0, SimpleTest.arrayMaximalAdjacentDifference(new int[]{5, 5, 5}));
    }

    @Test
    void maxAdjacentDiff_negativeNumbers() {
        assertEquals(10, SimpleTest.arrayMaximalAdjacentDifference(new int[]{-5, 5}));
    }

    @Test
    void maxAdjacentDiff_largeAndSmall() {
        assertEquals(99, SimpleTest.arrayMaximalAdjacentDifference(new int[]{1, 100, 3}));
    }

    @Test
    void maxAdjacentDiff_twoElements() {
        assertEquals(7, SimpleTest.arrayMaximalAdjacentDifference(new int[]{3, 10}));
    }

    @Test
    void maxAdjacentDiff_descendingArray() {
        // [10, 7, 3, 1] -> diffs: 3, 4, 2 -> max=4
        assertEquals(4, SimpleTest.arrayMaximalAdjacentDifference(new int[]{10, 7, 3, 1}));
    }

    // ---- isIPv4Address tests ----

    @Test
    void isIPv4_validAddress() {
        assertTrue(SimpleTest.isIPv4Address("192.168.0.1"));
    }

    @Test
    void isIPv4_allZeros() {
        assertTrue(SimpleTest.isIPv4Address("0.0.0.0"));
    }

    @Test
    void isIPv4_singleNumber() {
        // "1" splits to ["1"] which is valid per the code's logic
        assertTrue(SimpleTest.isIPv4Address("1"));
    }

    @Test
    void isIPv4_nonNumeric() {
        assertFalse(SimpleTest.isIPv4Address("abc.def.ghi.jkl"));
    }

    @Test
    void isIPv4_negativeNumber() {
        // "-1" parseInt = -1, which is < 0, so false
        assertFalse(SimpleTest.isIPv4Address("-1.0.0.0"));
    }

    @Test
    void isIPv4_emptyString() {
        // "" splits to [""], parseInt throws -> false
        assertFalse(SimpleTest.isIPv4Address(""));
    }

    @Test
    void isIPv4_numberTooLarge() {
        // 500 is not < 500 -> returns false
        assertFalse(SimpleTest.isIPv4Address("500.0.0.0"));
    }

    @Test
    void isIPv4_number499IsValid() {
        // 499 >= 0 && 499 < 500 -> true (note: the code allows 0-499, not strict IPv4)
        assertTrue(SimpleTest.isIPv4Address("499.0.0.0"));
    }
}
