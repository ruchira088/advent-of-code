package com.ruchij.twentytwentysix;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class DayFourTest {
    private final DayFour dayFour = new DayFour();

    @Nested
    class GetRepeatingPatternLength {
        private int length(String barcode) {
            return dayFour.getRepeatingPatternLength(barcode);
        }

        @Test
        void fullyReadableBarcodeWithTrailingPartialRepeat() {
            // "rgb" repeated, with the final "gb" cut off
            assertEquals(3, length("rgbrgbrgbr"));
        }

        @Test
        void wildcardCanBeFilledFromALaterRepeat() {
            // "vr" produces "vrv"
            assertEquals(2, length("?rv"));
        }

        @Test
        void mostlyIllegibleBarcode() {
            // e.g. "ovyvo" produces "ovyvoovy"
            assertEquals(5, length("o??v???y"));
        }

        @Test
        void wildcardsOnBothSidesOfKnownColors() {
            // e.g. "bvbg" produces "bvbgbvbg"
            assertEquals(4, length("??bg?v??"));
        }

        @Test
        void singleKnownColor() {
            // "b" produces "bbbbbbbb"
            assertEquals(1, length("??b?????"));
        }

        @Test
        void fullyIllegibleBarcode() {
            // any single color works, e.g. "r" produces "rrr"
            assertEquals(1, length("???"));
        }

        @Test
        void noRepetitionNeedsTheWholeBarcode() {
            assertEquals(3, length("rgb"));
            assertEquals(2, length("ro"));
        }

        @Test
        void singleColorBarcode() {
            assertEquals(1, length("r"));
            assertEquals(1, length("?"));
        }
    }

    @Nested
    class IsMatchWithLength {
        @Test
        void usesTheFirstLengthCharactersAsThePattern() {
            assertEquals("rgb", dayFour.isMatch("rgbrgbrgbr", 3));
        }

        @Test
        void fillsWildcardFromALaterRepeat() {
            // pattern starts as "?r"; the 'v' at index 2 lands on the '?'
            assertEquals("vr", dayFour.isMatch("?rv", 2));
        }

        @Test
        void keepsWildcardsThatAreNeverResolved() {
            // positions 1 and 4 (mod 5) are '?' everywhere in the barcode
            assertEquals("o?yv?", dayFour.isMatch("o??v???y", 5));
        }

        @Test
        void returnsNullWhenLengthDoesNotFit() {
            assertNull(dayFour.isMatch("rgbrgb", 2));
            // index 3 is 'v' but index 7 is 'y'
            assertNull(dayFour.isMatch("o??v???y", 4));
        }

        @Test
        void wholeBarcodeAlwaysMatchesItself() {
            assertEquals("rgb", dayFour.isMatch("rgb", 3));
        }
    }

    @Nested
    class IsMatchWithPattern {
        @Test
        void exactRepeats() {
            assertEquals("rgb", dayFour.isMatch("rgbrgb", "rgb"));
        }

        @Test
        void inputSameLengthAsPattern() {
            assertEquals("rgb", dayFour.isMatch("rgb", "rgb"));
        }

        @Test
        void trailingPartialRepeatReturnsTheFullPattern() {
            assertEquals("rgb", dayFour.isMatch("rgbrgbrgbr", "rgb"));
        }

        @Test
        void inputShorterThanPatternReturnsTheFullPattern() {
            assertEquals("rgb", dayFour.isMatch("rg", "rgb"));
        }

        @Test
        void wildcardInPatternIsFilledFromInput() {
            assertEquals("rgb", dayFour.isMatch("rgb", "?gb"));
        }

        @Test
        void wildcardInInputIsFilledFromPattern() {
            assertEquals("rgb", dayFour.isMatch("?gb", "rgb"));
        }

        @Test
        void wildcardInBothStaysAWildcard() {
            assertEquals("r?b", dayFour.isMatch("r?b", "r?b"));
        }

        @Test
        void returnsNullOnConflictingColor() {
            assertNull(dayFour.isMatch("rgo", "rgb"));
            assertNull(dayFour.isMatch("rgbrgo", "rgb"));
            assertNull(dayFour.isMatch("rgbrx", "rgb"));
        }
    }
}
