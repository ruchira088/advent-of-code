package com.ruchij.twentytwentysix;

import java.util.stream.Stream;

import com.ruchij.JavaSolution;

public class DayFour implements JavaSolution {
    @Override
    public Object solve(Stream<String> input) {
        return input.map(this::getRepeatingPatternLength).reduce((x, y) -> x + y);
    }

    int getRepeatingPatternLength(String input) {
        String result = null;

        for (int i = 1; i <= input.length(); i++) {
            result = isMatch(input, i);

            if (result != null) {
                break;
            }
        }

        return result != null ? result.length() : 1;
    }

    String isMatch(String input, int length) {
        return isMatch(input, input.substring(0, length));
    }

    String isMatch(String input, String pattern) {
        var builder = new StringBuilder();
       
        for (int i = 0; i < pattern.length(); i++) {
            if (input.length() <= i) {
                builder.append(pattern.charAt(i));
            } else if (input.charAt(i) == '?' || pattern.charAt(i) == '?' || input.charAt(i) == pattern.charAt(i)) {
                builder.append(input.charAt(i) == '?' ? pattern.charAt(i) : input.charAt(i));
            } else {
                return null;
            }
       }

       if (input.length() < pattern.length()) {
            return builder.toString();
       }

       return isMatch(input.substring(pattern.length()), builder.toString());
    }
}
