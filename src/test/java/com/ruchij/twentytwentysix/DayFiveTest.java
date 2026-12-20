package com.ruchij.twentytwentysix;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DayFiveTest {
    private final DayFive dayFive = new DayFive();

    @Nested
    class Multiplier {
        private long multiply(int multiplier, long value) {
            return dayFive.new Multiplier(multiplier).transform(value);
        }

        @Test
        void multipliesValue() {
            assertEquals(15, multiply(3, 5));
            assertEquals(5, multiply(1, 5));
        }

        @Test
        void zeroGivesZero() {
            assertEquals(0, multiply(0, 5));
            assertEquals(0, multiply(3, 0));
        }

        @Test
        void resultLargerThanAnInt() {
            assertEquals(6_000_000_000L, multiply(2, 3_000_000_000L));
            assertEquals(4_000_000_000L, multiply(2_000_000_000, 2));
        }
    }

    @Nested
    class Divider {
        private long divide(int divider, long value) {
            return dayFive.new Divider(divider).transform(value);
        }

        @Test
        void dividesExactly() {
            assertEquals(5, divide(3, 15));
            assertEquals(15, divide(1, 15));
            assertEquals(0, divide(3, 0));
        }

        @Test
        void dropsTheRemainder() {
            assertEquals(3, divide(2, 7));
            assertEquals(0, divide(10, 9));
        }
    }

    @Nested
    class DigitMapper {
        private long map(int from, int to, long value) {
            return dayFive.new DigitMapper(from, to).transform(value);
        }

        @Test
        void replacesEveryMatchingDigit() {
            assertEquals(193, map(2, 9, 123));
            assertEquals(9919, map(2, 9, 2212));
        }

        @Test
        void leavesValueAloneWhenDigitIsAbsent() {
            assertEquals(123, map(7, 9, 123));
        }

        @Test
        void leadingZerosAreDropped() {
            // "123" becomes "023"
            assertEquals(23, map(1, 0, 123));
            assertEquals(0, map(1, 0, 111));
        }

        @Test
        void replacesZero() {
            assertEquals(5, map(0, 5, 0));
            assertEquals(1551, map(0, 5, 1001));
        }
    }

    @Nested
    class KeyPress {
        private long press(int key, long value) {
            return dayFive.new KeyPress(key).transform(value);
        }

        @Test
        void appendsDigit() {
            assertEquals(123, press(3, 12));
            assertEquals(120, press(0, 12));
        }

        @Test
        void replacesAnInitialZero() {
            assertEquals(5, press(5, 0));
            assertEquals(0, press(0, 0));
        }
    }

    @Nested
    class Oct {
        private long oct(long value) {
            return dayFive.new Oct().transform(value);
        }

        @Test
        void singleOctalDigitIsUnchanged() {
            assertEquals(0, oct(0));
            assertEquals(7, oct(7));
        }

        @Test
        void convertsDecimalToOctalDigits() {
            assertEquals(10, oct(8));
            assertEquals(77, oct(63));
            assertEquals(100, oct(64));
            assertEquals(144, oct(100));
        }
    }

    @Nested
    class Backspace {
        private long backspace(long value) {
            return dayFive.new Backspace().transform(value);
        }

        @Test
        void removesLastDigit() {
            assertEquals(12, backspace(123));
            assertEquals(10, backspace(100));
        }

        @Test
        void singleDigitBecomesZero() {
            assertEquals(0, backspace(7));
            assertEquals(0, backspace(0));
        }
    }
}
