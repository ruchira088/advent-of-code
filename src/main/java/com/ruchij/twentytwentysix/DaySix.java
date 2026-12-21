package com.ruchij.twentytwentysix;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.ruchij.JavaSolution;

public class DaySix implements JavaSolution {
    @Override
    public Object solve(Stream<String> input) {
        Map<Long, Set<Long>> nodes = getNodes(input);

        while (nodes.size() != 1) {
            nodes = trimEdges(nodes);
        }

        return new ArrayList<>(nodes.keySet()).getFirst();
    }

    Map<Long, Set<Long>> trimEdges(Map<Long, Set<Long>> nodes) {
        var result = new HashMap<>(nodes);

        for (var node: nodes.entrySet()) {
            if (node.getValue().size() < 4) {
                result.remove(node.getKey());

                for (var subNode : node.getValue()) {
                    var current = result.get(subNode);

                    if (current != null) {
                        var subNodes = new HashSet<>(result.get(subNode));
                        subNodes.remove(node.getKey());
                        result.put(subNode, subNodes);
                    }
                }
            }
        }

        return result;
    }

    Map<Long, Set<Long>> getNodes(Stream<String> input) {
        List<Map.Entry<Long, Set<Long>>> nodeList = input.map(this::parseLine).toList();
        Map<Long, Set<Long>> nodes = new HashMap<>();

        for (Map.Entry<Long, Set<Long>> node : nodeList) {
            Long primary = node.getKey();
            var primaryNode = nodes.getOrDefault(primary, new HashSet<>());

            for (Long secondary : node.getValue()) {
                primaryNode.add(secondary);
                nodes.put(primary, primaryNode);

                var secondaryNode = nodes.getOrDefault(secondary, new HashSet<>());
                secondaryNode.add(primary);
                nodes.put(secondary, secondaryNode);
            }
        }

        return nodes;
    }

    Map.Entry<Long, Set<Long>> parseLine(String line) {
        String[] split = line.split("-");

        if (split.length != 2) {
            throw new RuntimeException("The line should be split into 2");
        }

        Long node = Long.parseLong(split[0]);
        Set<Long> nodes = 
            Arrays.stream(split[1].split(","))
                .map(Long::parseLong)
                .collect(Collectors.toSet());

        return Map.entry(node, nodes);
    }
}
