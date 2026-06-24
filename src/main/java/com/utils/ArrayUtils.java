package com.utils;

import java.util.function.IntBinaryOperator;

/**
 * Shared array utility methods for common LeetCode patterns.
 */
public class ArrayUtils {

    private ArrayUtils() {
        // Utility class, no instantiation
    }

    /**
     * Applies an operation to each pair of adjacent elements and reduces the results
     * using the provided combiner. Useful for finding max/min differences, checking
     * ordering, etc.
     *
     * @param array    the input array
     * @param pairOp   operation applied to each adjacent pair (arr[i], arr[i+1])
     * @param identity the identity value for the reduction
     * @param combiner combines the running result with each pairOp result
     * @return the reduced result across all adjacent pairs
     */
    public static int reduceAdjacentPairs(int[] array, IntBinaryOperator pairOp,
                                          int identity, IntBinaryOperator combiner) {
        if (array == null || array.length < 2) {
            return identity;
        }
        int result = identity;
        for (int i = 0; i < array.length - 1; i++) {
            int pairResult = pairOp.applyAsInt(array[i], array[i + 1]);
            result = combiner.applyAsInt(result, pairResult);
        }
        return result;
    }

    /**
     * Returns the maximum absolute difference between adjacent elements.
     */
    public static int maxAdjacentDifference(int[] array) {
        return reduceAdjacentPairs(
                array,
                (a, b) -> Math.abs(a - b),
                Integer.MIN_VALUE,
                Math::max
        );
    }
}
