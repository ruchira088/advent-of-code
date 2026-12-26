package com.ruchij.twentytwentysix;

import java.util.stream.Stream;

import com.ruchij.JavaSolution;

public class DayEight implements JavaSolution {
    @Override
    public Object solve(Stream<String> input) {
        var seed = "hgvrmpqj";
        var start = 1557;
        var length = 16;

        var builder = new StringBuilder();

        for (long i = start; i < start + length; i++) {
            builder.append(findLetter(seed, i-1 + 100000000000000L));
        }

        return builder.toString();
    }

    String findLetter(String seed, long index) {

        if (seed.length() > index) {
            int indexOfChar = (int) index;
            return seed.substring(indexOfChar, indexOfChar + 1);
        }
        long step = (long) (Math.sqrt(8 * (index - seed.length()) + 1) / 2 - 0.5);

        long start = seed.length() + (step * (step + 1)) / 2;

        long diff = index - start;

        return findLetter(seed, 2 * step - diff);
    }

    String findPassword(String seed, int start, int length) {
        int step = 1;

        while (seed.length() < start + length) {
            seed += reverse(seed.substring(step - 1, 2 * step - 1));
            step++;
        }

        return seed.substring(start - 1, start + length - 1);
    }

    String reverse(String string) {
        return new StringBuilder(string).reverse().toString();
    }
}
