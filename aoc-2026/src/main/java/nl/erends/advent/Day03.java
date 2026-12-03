package nl.erends.advent;

import nl.erends.advent.util.AbstractProblem;
import nl.erends.advent.util.Coord;
import nl.erends.advent.util.Util;

import java.util.List;

/**
 * <h1>--- Day 3: Foggy Forest ---</h1>
 * <p>The train comes to a stop in a large, misty forest. The Elves are here for
 * petrichor, and they need the highest quality petrichor possible. That's where
 * you come in. The Elves hand you a map of all of the trees in the area. Your
 * job is to count the number of times that four trees occur exactly at the four
 * corners of a grid-aligned square.</p>
 * <p><a href="https://adventofcode.com/2026/day/3">2026 Day 3</a></p>
 */
public class Day03 extends AbstractProblem<List<String>, Integer> {

    char[][] grid;

    void main() {
        new Day03().setAndSolve(Util.readInput(2026, 3));
    }

    @Override
    protected Integer solve1() {
        int numSquares = 0;
        answer2 = 0;
        readGrid();
        for (int yA = 0; yA < grid.length - 1; yA++) {
            for (int xA = 0; xA < grid.length - 1; xA++) {
                Coord a = Coord.of(xA, yA);
                if (!hasTree(a)) continue;
                for (int xB = xA + 1; xB < grid.length; xB++) {
                    Coord b = Coord.of(xB, yA);
                    if (isTreeSquare(a, b)) {
                        numSquares++;
                    }
                    checkWonkySquare(a, xB);
                }
            }
        }
        answer2 = numSquares + answer2;
        return numSquares;
    }

    private void checkWonkySquare(Coord a, int xB) {
        for (int yB = a.y() + 1; yB < grid.length; yB++) {
            Coord b = Coord.of(xB, yB);
            if (isTreeSquare(a, b)) {
                answer2++;
            }
        }
    }

    private void readGrid() {
        grid = new char[input.size()][];
        for (int i = 0; i < input.size(); i++) {
            grid[i] = input.get(i).toCharArray();
        }
    }
    
    private boolean hasTree(Coord coord) {
        try {
            return grid[coord.y()][coord.x()] == '#';
        } catch (ArrayIndexOutOfBoundsException _) {
            return false;
        }
    }
    
    private boolean isTreeSquare(Coord a, Coord b) {
        int dx = b.x() - a.x();
        int dy = b.y() - a.y();
        Coord c = a.addDirection(-dy, dx);
        Coord d = b.addDirection(-dy, dx);
        return hasTree(b) && hasTree(c) && hasTree(d);
    }
}
