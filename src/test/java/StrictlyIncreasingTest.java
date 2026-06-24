import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StrictlyIncreasingTest {

    @Test
    void arrayChange_allOnes_returnsTotalMovesNeeded() {
        assertEquals(3, StrictlyIncreasing.arrayChange(new int[]{1, 1, 1}));
    }

    @Test
    void arrayChange_alreadyStrictlyIncreasing_returnsZero() {
        assertEquals(0, StrictlyIncreasing.arrayChange(new int[]{1, 2, 3}));
    }

    @Test
    void arrayChange_descendingArray_returnsCorrectMoves() {
        // [3, 2, 1] -> need 2 moves to make 2->4, then 2 moves to make 1->5 = total 5? Let's trace:
        // i=0: 3 >= 2 -> moves = 3-2+1 = 2, counter=2, arr=[3,4,1]
        // i=1: 4 >= 1 -> moves = 4-1+1 = 4, counter=6, arr=[3,4,5]
        assertEquals(6, StrictlyIncreasing.arrayChange(new int[]{3, 2, 1}));
    }

    @Test
    void arrayChange_singleElement_returnsZero() {
        assertEquals(0, StrictlyIncreasing.arrayChange(new int[]{5}));
    }

    @Test
    void arrayChange_twoEqualElements_returnsOne() {
        assertEquals(1, StrictlyIncreasing.arrayChange(new int[]{5, 5}));
    }

    @Test
    void arrayChange_negativeNumbers() {
        // [-1, -2] -> -1 >= -2 is true, moves = -1 - (-2) + 1 = 2, counter=2, arr=[-1, 0]
        assertEquals(2, StrictlyIncreasing.arrayChange(new int[]{-1, -2}));
    }

    @Test
    void arrayChange_largeGap_returnsZero() {
        assertEquals(0, StrictlyIncreasing.arrayChange(new int[]{1, 100, 200}));
    }
}
