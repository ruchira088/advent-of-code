package com.ruchij.twentytwentysix;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import com.ruchij.JavaSolution;

public class DaySeven implements JavaSolution {
    @Override
    public Object solve(Stream<String> input) {
        return findId("X", input.map(this::parseLine).toList());
    }

    sealed interface Location permits Simple, Relative, Between {
        String id();
    }

    record Simple(String id, int x, int y) implements Location {}
    record Relative(String id, String relativeTo, int xDiff, int yDiff) implements Location {
    }
    record Between(String id, String from, String to) implements Location {}

    record Coordinate(int x, int y) {}

    Location parseLine(String line) {
        var split = line.split("is");
        String id = split[0].trim();
        String remainder = split[1].trim();

        if (remainder.contains("at")) {
            var coordinates = remainder.split(" ")[1].split(",");
            return new Simple(id, Integer.parseInt(coordinates[0]), Integer.parseInt(coordinates[1]));
        } else if (remainder.contains("between")) {
            var words = remainder.split(" ");
            return new Between(id, words[1], words[3]);
        } else if (remainder.contains("from")) {
            var words = remainder.split(" ");
            var coordinates = words[0].split(",");
            var relativeTo = words[2];
            return new Relative(id, relativeTo, Integer.parseInt(coordinates[0]), Integer.parseInt(coordinates[1]));
        } else {
            throw new IllegalArgumentException("Unable to parse \"%s\"".formatted(line));
        }
    }

    Coordinate findId(String id, List<Location> locations) {
        Map<String, Location> idToLocations = new HashMap<>();

        for (Location location: locations) {
            idToLocations.put(location.id(), location);
        }

        return findId(id, idToLocations);
    }

    Coordinate findId(String id, Map<String, Location> locations) {
        var location = locations.get(id);

        if (location == null) {
            throw new RuntimeException("Unable to find location for %s".formatted(id));
        }

        if (location instanceof Simple simple) {
            return new Coordinate(simple.x(), simple.y());
        } else if (location instanceof Relative relative) {
            var relativeCoordinate = findId(relative.relativeTo(), locations);
            var coordinate = new Coordinate(relativeCoordinate.x + relative.xDiff, relativeCoordinate.y + relative.yDiff);
            locations.put(id, new Simple(id, coordinate.x(), coordinate.y()));
            return coordinate;
        } else if (location instanceof Between between) {
            var from = findId(between.from, locations);
            var to = findId(between.to, locations);
            var coordinate = new Coordinate((from.x + to.x)/2, (from.y + to.y)/2);
            locations.put(id, new Simple(id, coordinate.x(), coordinate.y()));
            return coordinate;
        } else {
            throw new RuntimeException("Unexpected location: %s".formatted(location));
        }
    }


}
