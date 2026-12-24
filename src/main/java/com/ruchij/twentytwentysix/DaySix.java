package com.ruchij.twentytwentysix;


import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;


import com.ruchij.JavaSolution;

public class DaySix implements JavaSolution {
    record Coordinate(int x, int y) {}
    record Trip(int a, int b) {}

    @Override
    public Object solve(Stream<String> input) {
        Map<Integer, Set<Integer>> nodes = getNodes(input);
        Map<Integer, Coordinate> known = new HashMap<>();
        Set<Coordinate> occupied = new HashSet<>();
        Map<Trip, Integer> distances = new HashMap<>();

        known.put(1, new Coordinate(47, 30));
        known.put(2, new Coordinate(29, 59));
        known.put(3, new Coordinate(56, 35));

        for (var coordinate : known.values()) {
            occupied.add(coordinate);
        }

        var target = 2026;
        boolean found = false;
        
        while (!found) {
            for (int node : nodes.keySet()) {
                var targetPossible = candidates(nodes, known, distances, target);
                var uniqueTargets = targetPossible.stream().filter(coordinate -> !occupied.contains(coordinate)).toList();

                if (uniqueTargets.size() == 1) {
                    return uniqueTargets.getFirst();
                }

                if (known.get(node) == null) {
                    var possible = candidates(nodes, known, distances, node);

                    var unique = possible.stream().filter(coordinate -> !occupied.contains(coordinate)).toList();

                    if (unique.size() == 1) {
                        IO.println(node);
                        known.put(node, unique.getFirst());
                        occupied.add(unique.getFirst());
                    }
                }
            }
        }

        return known.get(target);
    }

    Set<Coordinate> candidates(
        Map<Integer, Set<Integer>> nodes, 
        Map<Integer, Coordinate> known, 
        Map<Trip, Integer> distances,
        int target
    ) {
        var possible = new HashSet<Coordinate>();
        var currentDistancesFromTarget = new HashMap<Coordinate, Integer>();

        if (known.get(target) != null) {
            return Set.of(known.get(target));
        } else {
            for (Map.Entry<Integer, Coordinate> node : known.entrySet()) {
                Integer distance = distances.get(new Trip(node.getKey(), target));
                
                if (distance == null) {
                    distance = findDistance(nodes, node.getKey(), target);
                    distances.put(new Trip(node.getKey(), target), distance);
                    distances.put(new Trip(target, node.getKey()), distance);
                }

                currentDistancesFromTarget.put(node.getValue(), distance);
            }

            var coordinate = new ArrayList<Coordinate>(currentDistancesFromTarget.keySet()).get(0);
            var distance = currentDistancesFromTarget.getOrDefault(coordinate, 0);

            for (int x = coordinate.x - distance; x <= coordinate.x + distance; x++) {
                for (int y = coordinate.y - distance; y <= coordinate.y + distance; y++) {
                    var testCoordinate = new Coordinate(x, y);
                    boolean match = true;
                    for (Map.Entry<Coordinate, Integer> current : currentDistancesFromTarget.entrySet()) {
                        if (steps(current.getKey(), testCoordinate) != current.getValue()) {
                            match = false;
                            break;
                        }
                    }

                    if (match) {
                        possible.add(testCoordinate);
                    }
                }
            }
        }


        return possible;
    }

    int steps(Coordinate start, Coordinate end) {
        return Math.abs(start.x - end.x) + Math.abs(start.y - end.y);
    }

    record Entry(Integer node, Integer steps) {}

    Integer findDistance(Map<Integer, Set<Integer>> nodes, Integer A, Integer B) {
        var visited = new HashSet<Integer>();
        var queue = new ArrayDeque<Entry>();
        queue.add(new Entry(A, 0));

        while (!queue.isEmpty()) {
            var entry = queue.poll();

            if (entry.node.equals(B)) {
                return entry.steps;
            }

            if (!visited.contains(entry.node())) {
                visited.add(entry.node());

                var connectedNodes = nodes.getOrDefault(entry.node, new HashSet<>());

                for (var connectedNode : connectedNodes) {
                    queue.add(new Entry(connectedNode, entry.steps() + 1));
                }
            }
        }

        throw new RuntimeException("Enable to find route from %s to %s".formatted(A, B));

    }

    Map<Integer, Set<Integer>> trimEdges(Map<Integer, Set<Integer>> nodes) {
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

    Map<Integer, Set<Integer>> getNodes(Stream<String> input) {
        List<Map.Entry<Integer, Set<Integer>>> nodeList = input.map(this::parseLine).toList();
        Map<Integer, Set<Integer>> nodes = new HashMap<>();

        for (Map.Entry<Integer, Set<Integer>> node : nodeList) {
            Integer primary = node.getKey();
            var primaryNode = nodes.getOrDefault(primary, new HashSet<>());

            for (Integer secondary : node.getValue()) {
                primaryNode.add(secondary);
                nodes.put(primary, primaryNode);

                var secondaryNode = nodes.getOrDefault(secondary, new HashSet<>());
                secondaryNode.add(primary);
                nodes.put(secondary, secondaryNode);
            }
        }

        return nodes;
    }

    Map.Entry<Integer, Set<Integer>> parseLine(String line) {
        String[] split = line.split("-");

        if (split.length != 2) {
            throw new RuntimeException("The line should be split into 2");
        }

        Integer node = Integer.parseInt(split[0]);
        Set<Integer> nodes = 
            Arrays.stream(split[1].split(","))
                .map(Integer::parseInt)
                .collect(Collectors.toSet());

        return Map.entry(node, nodes);
    }
}
