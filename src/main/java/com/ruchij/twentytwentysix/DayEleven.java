package com.ruchij.twentytwentysix;

import java.util.Arrays;
import java.util.Optional;
import java.util.stream.Stream;

import com.ruchij.JavaSolution;

public class DayEleven implements JavaSolution {
    @Override
    public Object solve(Stream<String> input) {
        var operations = input.map(line -> parse(line, "acc")).toList();
        long acc = 2026;

        for (Operation operation : operations) {
            acc = operation.execute(acc);
        }

        return acc;
    }

    enum Equality {
        GreaterThan('>'), LessThan('<');

        char symbol;

        Equality(char symbol) {
            this.symbol = symbol;
        }

        static Equality parse(String character) {
            return Arrays.stream(Equality.values())
            .filter(e -> String.valueOf(e.symbol).equalsIgnoreCase(character))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("Unable to parse \"%s\" as an Equality sign"));
        } 
    }

    sealed interface Operation permits Add, Minus {
        Optional<Condition> condition();
        
        abstract long run(long acc);
        
        default long execute(long acc) {
            boolean shouldRun = condition().map(x -> x.shouldRun(acc)).orElse(true);
            if (shouldRun) {
                return run(acc);
            } else {
                return acc;
            }
        }
    }

    record Condition(Equality equality, long value) {
        boolean shouldRun(long acc) {
            if (equality == Equality.GreaterThan) {
                return acc > value;
            } else {
                return acc < value;
            }
        }
    }

    record Add(long value, Optional<Condition> condition) implements Operation {
        @Override
        public long run(long acc) {
            return acc + value;
        }
    }
    
    record Minus(long value, Optional<Condition> condition) implements Operation {
        @Override
        public long run(long acc) {
            return value - acc;
        }
    }

    Operation parse(String line, String register) {
        var phrases = line.split("=");

        if (phrases.length != 2) {
            throw new IllegalArgumentException("Unexpected string: %s".formatted(line));
        }

        if (!phrases[0].trim().equalsIgnoreCase(register)) {
            throw new IllegalArgumentException("Register name mismatch %s, %s".formatted(phrases[0].trim(), register));
        }

        String operation = phrases[1].trim();
        Optional<Condition> condition = Optional.empty();

        if (operation.contains("if")) {
            var split = operation.split("if");
            operation = split[0].trim();

            var terms = split[1].trim().split(" ");

            if (!terms[0].trim().equalsIgnoreCase(register)) {
                throw new IllegalArgumentException("Register name mismatch");
            }

            condition = Optional.ofNullable(new Condition(Equality.parse(terms[1].trim()), Long.parseLong(terms[2])));
        }

        if (operation.contains("+")) {
            long value = Long.parseLong(operation.split("\\+")[1].trim());
            return new Add(value, condition);
        } else if (operation.contains("-")) {
            long value = Long.parseLong(operation.split("\\- %s".formatted(register))[0].trim());
            return new Minus(value, condition);
        } else {
            throw new IllegalArgumentException("Unable to parse line: %s".formatted(line));
        }
    }
}
