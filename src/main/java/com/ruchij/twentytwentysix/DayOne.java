package com.ruchij.twentytwentysix;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.BinaryOperator;

public class DayOne implements com.ruchij.JavaSolution {

    @Override
    public Object solve(java.util.stream.Stream<String> input) {
        HashMap<Integer, Integer> frequencyMap = new HashMap<>();
        for (int value : input.mapToInt(Integer::parseInt).toArray()) {
            frequencyMap.put(value, frequencyMap.getOrDefault(value, 0) + 1);
        }

        return frequencyMap.entrySet().stream()
            .sorted(extracted())
            .limit(3)
            .map(Entry::getKey)
            .reduce(1, multiply());
    }

    private BinaryOperator<Integer> multiply() {
        return new BinaryOperator<Integer>() {

            @Override
            public Integer apply(Integer t, Integer u) {
              return t * u;
            }

            
        };
    }

    private Comparator<Entry<Integer, Integer>> extracted() {
        return new Comparator<Map.Entry<Integer, Integer>>() {
            @Override
            public int compare(Entry<Integer, Integer> o1, Entry<Integer, Integer> o2) {
                return  o1.getValue() - o2.getValue();
            }
        };
    }
}
