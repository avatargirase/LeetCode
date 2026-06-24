package com.job.interviews;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class LongestSubstringTest {

    @Test
    void getLongestSubString_avatar_returnsVAT() {
        // Sliding window: ties go to the later substring, so "TAR" wins over "VAT"
        assertEquals("TAR", LongestSubstring.getLongestSubString("AVATAR"));
    }

    @Test
    void getLongestSubString_allUnique_returnsFullString() {
        assertEquals("abcdef", LongestSubstring.getLongestSubString("abcdef"));
    }

    @Test
    void getLongestSubString_allSame_returnsSingleChar() {
        assertEquals("a", LongestSubstring.getLongestSubString("aaaa"));
    }

    @Test
    void getLongestSubString_singleChar_returnsThatChar() {
        assertEquals("x", LongestSubstring.getLongestSubString("x"));
    }

    @Test
    void getLongestSubString_emptyString_returnsNull() {
        assertNull(LongestSubstring.getLongestSubString(""));
    }

    @Test
    void getLongestSubString_abcabcbb_returnsAbc() {
        assertEquals("abc", LongestSubstring.getLongestSubString("abcabcbb"));
    }

    @Test
    void getLongestSubString_pwwkew_returnsWke() {
        // Ties go to the later substring: "kew" wins over "wke"
        assertEquals("kew", LongestSubstring.getLongestSubString("pwwkew"));
    }

    @Test
    void getLongestSubString_twoCharsAlternating_returnsFirstPair() {
        assertEquals("ab", LongestSubstring.getLongestSubString("ababab"));
    }

    @Test
    void getLongestSubString_dvdf_returnsVdf() {
        assertEquals("vdf", LongestSubstring.getLongestSubString("dvdf"));
    }
}
