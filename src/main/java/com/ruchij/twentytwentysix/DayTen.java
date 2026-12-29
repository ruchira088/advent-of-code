package com.ruchij.twentytwentysix;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.stream.Stream;

import com.ruchij.JavaSolution;

public class DayTen implements JavaSolution {
    final Collection<Coordinate> DIFFS = List.of(
            new Coordinate(1, 0),
            new Coordinate(0, 1),
            new Coordinate(-1, 0),
            new Coordinate(0, -1));

    enum Tile {
        Path('.'), Crystal('#'), Robot('@'), Shelter('S');

        char symbol;

        Tile(char symbol) {
            this.symbol = symbol;
        }

        static Tile parse(char input) {
            return Arrays.stream(Tile.values())
                    .filter(tile -> tile.symbol == input)
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("Unable to parse '%s' as a tile".formatted(input)));
        }
    }

    record Coordinate(int x, int y) {
    }

    @Override
    public Object solve(Stream<String> input) {
        var grids = parse(input);
        long result = 1;

        for (var grid : grids) {
            var count = broadcastInstructions(grid);
            IO.println("Count: %s".formatted(count));
            result *= count;
        }

        return result;
    }

    record RobotPositions(Set<Coordinate> robots, int count, int score) {
    }


    int broadcastInstructions(Map<Coordinate, Tile> grid) {
        Map<Coordinate, Integer> distances = calculateDistances(grid);
        var robots = find(grid, Tile.Robot);
        var visited = new HashSet<Set<Coordinate>>();

        var queue = new PriorityQueue<RobotPositions>(
            Comparator.comparingInt(robotPositions -> robotPositions.score + robotPositions.count)
        );
        queue.add(new RobotPositions(robots, 0, getScore(robots, distances)));

        while (!queue.isEmpty()) {
            var positions = queue.poll();

            if (positions.score == 0) {
                return positions.count;
            } else if (!visited.contains(positions.robots)) {
                visited.add(positions.robots);

                for (var diff : DIFFS) {
                    var nextPostions = new HashSet<Coordinate>();

                    for (var robot : positions.robots) {
                        var next = new Coordinate(robot.x + diff.x, robot.y + diff.y);

                        if (distances.containsKey(next)) {
                            nextPostions.add(next);
                        } else {
                            nextPostions.add(robot);
                        }
                    }

                    var score = getScore(nextPostions, distances);
                    queue.add(new RobotPositions(nextPostions, positions.count + 1, score));
                }
            }
        }

        throw new RuntimeException("Unable to find broadcast message");
    }

    int getScore(Set<Coordinate> robots, Map<Coordinate, Integer> distances) {
        int score = 0;

        for (var robot : robots) {
            var distance = distances.get(robot);

            if (distance == null) {
                throw new RuntimeException("Distance is not defined for %s".formatted(robot));
            }

            score = Math.max(score, distance);
        }

        return score;
    }

    Map<Coordinate, Integer> calculateDistances(Map<Coordinate, Tile> grid) {
        var distances = new HashMap<Coordinate, Integer>();
        var shelters = find(grid, Tile.Shelter);

        for (Coordinate shelter : shelters) {
            fillDistances(distances, grid, shelter);
        }

        return distances;
    }

    record Position(Coordinate coordinate, int distance) {
    }

    void fillDistances(Map<Coordinate, Integer> distances, Map<Coordinate, Tile> grid, Coordinate shelter) {
        var queue = new ArrayDeque<Position>();
        queue.add(new Position(shelter, 0));

        while (!queue.isEmpty()) {
            var current = queue.poll();

            if (!distances.containsKey(current.coordinate)) {
                distances.put(current.coordinate, current.distance);

                for (Coordinate diff : DIFFS) {
                    var next = new Coordinate(current.coordinate.x + diff.x, current.coordinate.y + diff.y);
                    var tile = grid.get(next);

                    if (tile != null && tile != Tile.Crystal) {
                        queue.add(new Position(next, current.distance + 1));
                    }
                }
            }
        }
    }

    Set<Coordinate> find(Map<Coordinate, Tile> grid, Tile tile) {
        Set<Coordinate> coordinates = new HashSet<>();

        for (var entry : grid.entrySet()) {
            if (entry.getValue() == tile) {
                coordinates.add(entry.getKey());
            }
        }

        return coordinates;
    }

    List<Map<Coordinate, Tile>> parse(Stream<String> input) {
        List<Map<Coordinate, Tile>> grids = new ArrayList<>();
        Map<Coordinate, Tile> grid = new HashMap<>();

        int y = 0;

        for (String line : input.toList()) {
            if (line.trim().isEmpty()) {
                y = 0;
                grids.add(grid);
                grid = new HashMap<>();
            } else {
                char[] chars = line.toCharArray();
                for (int x = 0; x < chars.length; x++) {
                    var coordinate = new Coordinate(x, y);
                    var tile = Tile.parse(chars[x]);

                    grid.put(coordinate, tile);
                }
            }

            y++;
        }

        if (!grid.isEmpty()) {
            grids.add(grid);
        }

        return grids;
    }
}
