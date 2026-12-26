package com.ruchij.twentytwentysix;

import java.util.stream.Stream;

import com.ruchij.JavaSolution;

public class DayEight implements JavaSolution {
    @Override
    public Object solve(Stream<String> input) {
        return findPassword("hgvrmpqj", 1557, 16);
    }

    String findPassword(String seed, int start, int length) {
        int step = 1;

        while (seed.length() < start + length) {
            seed += reverse(seed.substring(step - 1, 2 * step - 1));
            // IO.println("Step %s: %s".formatted(step, seed));
            step++;
        }

        return seed.substring(start - 1, start + length - 1);
    }

    String reverse(String string) {
        return new StringBuilder(string).reverse().toString();
    }
}
