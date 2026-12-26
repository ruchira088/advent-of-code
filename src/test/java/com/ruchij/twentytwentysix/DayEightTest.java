package com.ruchij.twentytwentysix;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DayEightTest {
    private final DayEight dayEight = new DayEight();

    @Nested
    class Reverse {
        private String reverse(String string) {
            return dayEight.reverse(string);
        }

        @Test
        void reversesCharacters() {
            assertEquals("cba", reverse("abc"));
            assertEquals("dcba", reverse("abcd"));
        }

        @Test
        void emptyStringStaysEmpty() {
            assertEquals("", reverse(""));
        }

        @Test
        void singleCharacterIsUnchanged() {
            assertEquals("a", reverse("a"));
        }

        @Test
        void palindromeIsUnchanged() {
            assertEquals("racecar", reverse("racecar"));
        }

        @Test
        void keepsRepeatedCharactersDigitsAndSpaces() {
            assertEquals("0011", reverse("1100"));
            assertEquals(" 2b a", reverse("a b2 "));
        }

        @Test
        void reversingTwiceGivesTheOriginal() {
            assertEquals("Advent 2026", reverse(reverse("Advent 2026")));
        }
    }
}
