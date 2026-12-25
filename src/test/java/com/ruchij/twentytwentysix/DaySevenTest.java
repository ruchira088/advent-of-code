package com.ruchij.twentytwentysix;

import java.util.List;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import com.ruchij.twentytwentysix.DaySeven.Between;
import com.ruchij.twentytwentysix.DaySeven.Relative;
import com.ruchij.twentytwentysix.DaySeven.Simple;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class DaySevenTest {
    private static final String EXAMPLE = """
            A is at 10606,13707
            B is +17,-161 from A
            C is -91,+60 from D
            E is at 10379,13888
            G is +0,-0 from H
            SHOVEL is between F and C
            F is at 9960,13817
            D is between E and B
            """;

    private final DaySeven daySeven = new DaySeven();

    @Nested
    class ParseLine {
        private DaySeven.Location parse(String line) {
            return daySeven.parseLine(line);
        }

        @Test
        void simpleLocation() {
            assertEquals(new Simple("A", 10606, 13707), parse("A is at 10606,13707"));
            assertEquals(new Simple("F", 9960, 13817), parse("F is at 9960,13817"));
        }

        @Test
        void relativeLocationWithMixedSigns() {
            assertEquals(new Relative("B", "A", 17, -161), parse("B is +17,-161 from A"));
            assertEquals(new Relative("C", "D", -91, 60), parse("C is -91,+60 from D"));
        }

        @Test
        void relativeLocationWithSignedZeros() {
            assertEquals(new Relative("G", "H", 0, 0), parse("G is +0,-0 from H"));
        }

        @Test
        void betweenLocation() {
            assertEquals(new Between("D", "E", "B"), parse("D is between E and B"));
        }

        @Test
        void multiCharacterId() {
            assertEquals(new Between("SHOVEL", "F", "C"), parse("SHOVEL is between F and C"));
        }

        @Test
        void parsesEveryLineOfTheExample() {
            assertEquals(
                    List.of(
                            new Simple("A", 10606, 13707),
                            new Relative("B", "A", 17, -161),
                            new Relative("C", "D", -91, 60),
                            new Simple("E", 10379, 13888),
                            new Relative("G", "H", 0, 0),
                            new Between("SHOVEL", "F", "C"),
                            new Simple("F", 9960, 13817),
                            new Between("D", "E", "B")
                    ),
                    EXAMPLE.lines().map(daySeven::parseLine).toList()
            );
        }

        @Test
        void unrecognisedLineThrows() {
            assertThrows(IllegalArgumentException.class, () -> parse("A is nowhere"));
        }
    }
}
