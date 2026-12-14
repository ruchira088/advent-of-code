package com.ruchij.twentytwentysix;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DayThreeTest {
    private static Object solve(String map) {
        return new DayThree().solve(map.strip().lines());
    }

    @Test
    void mapsWithOneSquare() {
        assertEquals(1, solve("""
                #...#
                .....
                .....
                .....
                #...#
                """));

        assertEquals(1, solve("""
                .#..#
                .....
                .....
                .#..#
                .....
                """));

        assertEquals(1, solve("""
                .....
                .....
                .##..
                .##..
                .....
                """));

        assertEquals(1, solve("""
                #.###
                .##.#
                ##.##
                .#.#.
                .##.#
                """));
    }

    @Test
    void mapsWithTwoSquares() {
        assertEquals(2, solve("""
                #..#
                .##.
                .##.
                #..#
                """));

        assertEquals(2, solve("""
                #...#
                .....
                ..#.#
                .....
                #.#.#
                """));

        assertEquals(2, solve("""
                #...#..
                .......
                ..#...#
                .......
                #...#..
                .......
                ..#...#
                """));

        assertEquals(2, solve("""
                .##..
                .##.#
                .....
                #.##.
                ..##.
                """));
    }

    @Test
    void mapWithFourSmallAndOneLargeSquare() {
        assertEquals(5, solve("""
                #.#.#
                .....
                #.#.#
                .....
                #.#.#
                """));
    }

    @Test
    void mapFullOfTrees() {
        assertEquals(30, solve("""
                #####
                #####
                #####
                #####
                #####
                """));
    }
}
