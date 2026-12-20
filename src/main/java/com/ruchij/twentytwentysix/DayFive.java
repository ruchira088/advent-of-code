package com.ruchij.twentytwentysix;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

import javax.swing.Painter;

import com.ruchij.JavaSolution;

public class DayFive implements JavaSolution {
    public interface Transformer {
        long transform(long value);
    }

    class Multiplier implements Transformer {
        private final int multipler;

        public Multiplier(int multipler) {
            this.multipler = multipler;
        }

        @Override
        public long transform(long value) {
            return multipler * value;
        }
    }

    public class Divider implements Transformer {
        private final int divider;

        public Divider(int divider) {
            this.divider = divider;
        }

        @Override
        public long transform(long value) {
            return value / divider;
        }
    }

    public class DigitMapper implements Transformer {
        private final int from;
        private final int to;

        public DigitMapper(int from, int to) {
            this.from = from;
            this.to = to;
        }

        @Override
        public long transform(long value) {
            var stringValue = 
                Arrays.stream(String.valueOf(value).split(""))
                    .map(digit -> digit.equalsIgnoreCase(String.valueOf(from)) ? String.valueOf(to) : digit)
                    .reduce("", (x, y) -> x + y);
            
            return Long.valueOf(stringValue);
        }}

    public class KeyPress implements Transformer {
        private final int key;

        public KeyPress(int key) {
            this.key = key;
        }

        @Override
        public long transform(long value) {
            return Long.valueOf(String.valueOf(value) + String.valueOf(key));
        }
    }

    public class Oct implements Transformer {
        @Override
        public long transform(long value) {
            return Long.valueOf(Long.toOctalString(value));
        }
    }

    public class Backspace implements Transformer {
        @Override
        public long transform(long value) {
            return value / 10;
        }
    }

    public record Tuple(long value, int count) {
    }

    @Override
    public Object solve(Stream<String> input) {
        List<Transformer> instructions = List.of(
            new Oct(),
            new DigitMapper(1, 9),
            new KeyPress(9),
            new Divider(3),
            new DigitMapper(0, 5),
            new Multiplier(9),
            new Backspace(),
            new Multiplier(7),
            new KeyPress(4)
        );

        Set<Long> values = new HashSet<Long>();
        values.add(0L);

        ArrayDeque<Tuple> queue = new ArrayDeque<Tuple>();
        queue.add(new Tuple(0L, 0));

        while (!queue.isEmpty()) {
            var entry = queue.poll();

            for (Transformer transformer : instructions) {
                var transformed = transformer.transform(entry.value);

                if (!values.contains(transformed)) {
                    values.add(transformed);

                    if (entry.count < 2) {
                        queue.add(new Tuple(transformed, entry.count + 1));
                    }
                }
            }   
        }

        return values.stream().reduce(0L, (x, y) -> x + y);
    }
}
