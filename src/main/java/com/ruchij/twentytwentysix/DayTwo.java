package com.ruchij.twentytwentysix;

import java.sql.Array;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

import com.ruchij.JavaSolution;

public class DayTwo implements JavaSolution {
    public enum Color {
        Red(0, "r"),
        Orange(1, "o"),
        Yellow(2, "y"),
        Green(3, "g"),
        Blue(4, "b"),
        Violet(5, "v");
        
        int index;
        int order;
        String symbol;

        Color(int index, String symbol) {
            this.index = index;
            this.order = index == 0 ? 6 : index;
            this.symbol = symbol;
        }

        public int distance(Color color) {
            int dist = color.index - this.index;

            if (dist < 1) {
                return Color.values().length + dist; 
            } else {
                return dist;
            }
        }

        static Color parse(String symbol) {
            return Arrays.stream(Color.values())
            .filter(color -> color.symbol.equalsIgnoreCase(symbol))
            .findFirst()
            .orElseThrow();
        }
    }


    @Override
    public Object solve(Stream<String> input) {
        List<Color> program = input.flatMap(line -> Arrays.stream(line.split("")))
        .map(Color::parse)
        .sorted(order())
        .toList();

        Color previous = Color.Red;
        long distance = 0;

        for (Color color : program) {
            distance += previous.distance(color);
            previous = color;
        }

        return distance;
    }


    private Comparator<Color> order() {
        return new Comparator<Color>() {

            @Override
            public int compare(Color o1, Color o2) {
                return o2.order - o1.order;
            }
            
        };
    }

}
