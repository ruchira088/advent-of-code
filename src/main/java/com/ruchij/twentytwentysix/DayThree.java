package com.ruchij.twentytwentysix;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

import com.ruchij.JavaSolution;

public class DayThree implements JavaSolution {
    enum Item {
        Tree('#'),
        Open('.');

        char symbol;

        Item(char symbol) {
            this.symbol = symbol;
        }

        static Item parse(char symbol) {
            return switch (symbol) {
                case '#' -> Tree;
                case '.' -> Open;
                default -> throw new IllegalArgumentException("Unknown symbol: " + symbol);
            };
        }
    }

    record Position(int row, int column) {
    }

    @Override
    public Object solve(Stream<String> input) {
        var map = new HashMap<Position, Item>();
        int row = 0;
        int count = 0;
        
        for (String line : input.toList()) {
            var charArray = line.toCharArray();            

            for (int column = 0; column < charArray.length; column++) {
                map.put(new Position(row, column), Item.parse(charArray[column]));
            }

            row++;
        }

        for (Map.Entry<Position, Item> entry: map.entrySet()) {
            count += checkSquares(map,  entry.getKey());
        }
        
        return count;
    }

    int checkSquares(Map<Position, Item> map, Position position) {
        int squareCount = 0;
        int length = 1;
        
        var item = map.get(position);

        if (item == Item.Tree) {
            while (length > 0) {
                if (map.get(new Position(position.row, position.column + length)) != null) {
                    squareCount += checkSquare(map, position, length) ? 1 : 0;
                    length++;     
                } else {
                    return squareCount;
                }
            }
        } else {
            return 0;
        }

        return squareCount;
    }

    boolean checkSquare(Map<Position, Item> map, Position position, int length) {
        boolean topRight = map.get(new Position(position.row, position.column + length)) == Item.Tree;

        if (!topRight) {
            return false;
        }

        boolean bottomRight = map.get(new Position(position.row + length, position.column + length)) == Item.Tree;

        if (!bottomRight) {
            return false;
        }

        boolean bottomLeft = map.get(new Position(position.row + length, position.column)) == Item.Tree;

        return bottomLeft;
    }
}
