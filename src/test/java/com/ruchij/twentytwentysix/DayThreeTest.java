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
                .#...
                ....#
                .....
                #....
                ...#.
                """));

        assertEquals(1, solve("""
                ..#..
                .....
                #...#
                .....
                ..#..
                """));

        assertEquals(1, solve("""
                ....#..
                .......
                #......
                .......
                ......#
                .......
                ..#....
                """));
    }

    @Test
    void mapsWithFourSmallOneMediumAndOneLargeSquare() {
        assertEquals(6, solve("""
                #..#..#
                .......
                .......
                #..#..#
                .......
                .......
                #..#..#
                """));

        assertEquals(6, solve("""
                ..#....
                ....#..
                .#....#
                ...#...
                #....#.
                ..#....
                ....#..
                """));
    }

    @Test
    void mapWithFiveSquares() {
        assertEquals(5, solve("""
                #.###
                .##.#
                ##.##
                .#.#.
                .##.#
                """));
    }

    @Test
    void mapFullOfTrees() {
        assertEquals(196, solve("""
                #######
                #######
                #######
                #######
                #######
                #######
                #######
                """));
    }
}
