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
        var map = parseGrid(input);
        int count = 0;

        for (Map.Entry<Position, Item> entry: map.entrySet()) {
            count += checkSquares(map,  entry.getKey());
        }

        return count;
    }

    private HashMap<Position, Item> parseGrid(Stream<String> input) {
        int row = 0;
        var map = new HashMap<Position, Item>();

        for (String line : input.toList()) {
            var charArray = line.toCharArray();   

            for (int column = 0; column < charArray.length; column++) {
                map.put(new Position(row, column), Item.parse(charArray[column]));
            }

            row++;
        }

        return map;
    }

    int checkSquares(Map<Position, Item> map, Position position) {
        int squareCount = 0;
        int width = 1;
        int height = 0;
        
        var item = map.get(position);

        if (item == Item.Tree) {
            while (width > 0) {
                while (height >= 0) {
                    if (map.get(new Position(position.row + height, position.column + width)) != null) {
                        squareCount += checkSquare(map, position, width, height) ? 1 : 0;
                        height++;     
                    } else if (height != 0) {
                        width++;
                        height = 0;
                    } else {
                        return squareCount;
                    }
                }
                
            }
        } else {
            return 0;
        }

        return squareCount;
    }

    boolean checkSquare(Map<Position, Item> map, Position position, int width, int height) {
        boolean topRight = map.get(new Position(position.row + height, position.column + width)) == Item.Tree;

        if (!topRight) {
            return false;
        }

        boolean bottomRight = map.get(new Position(position.row + height + width, position.column + width - height)) == Item.Tree;

        if (!bottomRight) {
            return false;
        }

        boolean bottomLeft = map.get(new Position(position.row + width, position.column - height)) == Item.Tree;

        return bottomLeft;
    }
}
