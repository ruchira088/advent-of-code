package com.ruchij.twentytwentysix;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;

import com.ruchij.JavaSolution;

public class DayTen implements JavaSolution {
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
            result *= instructionCount(grid);
        }

        return result;
    }

    record Trip(Coordinate coordinate, int count) {
    }

    int instructionCount(Map<Coordinate, Tile> grid) {
        var usedShelters = new HashSet<Coordinate>();
        var robots = getRobots(grid);
        int count = 0;

        for (var robot : robots) {
            var trip = findShelter(grid, robot);

            if (usedShelters.contains(trip.coordinate)) {
                throw new RuntimeException(String.format("There is already a robot at %s", trip.coordinate));
            } else {
                count += trip.count;
                usedShelters.add(trip.coordinate);
            }
        }

        return count;
    }

    Trip findShelter(Map<Coordinate, Tile> grid, Coordinate robot) {
        var queue = new ArrayDeque<Trip>();
        queue.add(new Trip(robot, 0));
        var visited = new HashSet<Coordinate>();

        while (!queue.isEmpty()) {
            var trip = queue.poll();

            if (!visited.contains(trip.coordinate)) {
                visited.add(trip.coordinate);

                var tile = grid.get(trip.coordinate);

                if (tile == Tile.Shelter) {
                    return trip;
                } else if (tile != null && tile != Tile.Crystal) {
                    for (var diff : Set.of(new Coordinate(1, 0), new Coordinate(0, 1), new Coordinate(-1, 0),
                            new Coordinate(0, -1))) {
                        var next = new Coordinate(trip.coordinate.x + diff.x, trip.coordinate.y + diff.y);

                        queue.add(new Trip(next, trip.count + 1));
                    }
                }

            }
        }

        return null;
    }

    Set<Coordinate> getRobots(Map<Coordinate, Tile> grid) {
        Set<Coordinate> robots = new HashSet<>();

        for (var entry : grid.entrySet()) {
            if (entry.getValue() == Tile.Robot) {
                robots.add(entry.getKey());
            }
        }

        return robots;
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
