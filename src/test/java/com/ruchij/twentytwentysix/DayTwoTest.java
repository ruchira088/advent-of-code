package com.ruchij.twentytwentysix;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DayTwoTest {
    @Test
    void test() {
        DayTwo.Color red = DayTwo.Color.Red;
        DayTwo.Color orange = DayTwo.Color.Orange;
        DayTwo.Color yellow = DayTwo.Color.Yellow;
        DayTwo.Color green = DayTwo.Color.Green;
        DayTwo.Color blue = DayTwo.Color.Blue;
        DayTwo.Color violet = DayTwo.Color.Violet;

        assertEquals(6, red.distance(red));
        assertEquals(1, red.distance(orange));
        assertEquals(2, red.distance(yellow));
        assertEquals(3, red.distance(green));
        assertEquals(4, red.distance(blue));
        assertEquals(5, red.distance(violet));


        assertEquals(5, orange.distance(red));
        assertEquals(6, orange.distance(orange));
        assertEquals(1, orange.distance(yellow));
        assertEquals(2, orange.distance(green));
        assertEquals(3, orange.distance(blue));
        assertEquals(4, orange.distance(violet));

        assertEquals(4, yellow.distance(red));
        assertEquals(5, yellow.distance(orange));
        assertEquals(6, yellow.distance(yellow));
        assertEquals(1, yellow.distance(green));
        assertEquals(2, yellow.distance(blue));
        assertEquals(3, yellow.distance(violet));

        assertEquals(3, green.distance(red));
        assertEquals(4, green.distance(orange));
        assertEquals(5, green.distance(yellow));
        assertEquals(6, green.distance(green));
        assertEquals(1, green.distance(blue));
        assertEquals(2, green.distance(violet));

        assertEquals(2, blue.distance(red));
        assertEquals(3, blue.distance(orange));
        assertEquals(4, blue.distance(yellow));
        assertEquals(5, blue.distance(green));
        assertEquals(6, blue.distance(blue));
        assertEquals(1, blue.distance(violet));

        assertEquals(1, violet.distance(red));
        assertEquals(2, violet.distance(orange));
        assertEquals(3, violet.distance(yellow));
        assertEquals(4, violet.distance(green));
        assertEquals(5, violet.distance(blue));
        assertEquals(6, violet.distance(violet));
    }
}
