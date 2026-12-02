package nl.erends.advent;

import nl.erends.advent.util.AbstractProblem;
import nl.erends.advent.util.Util;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * <h1>--- Day 2: Fulminating Farmland ---</h1>
 * <p>You ride the train to its first stop: a large farm surrounded by fields.
 * From a brief conversation, you learn that the robot's job is to follow a long
 * series of colorful waypoints. The waypoints appear in a repeating pattern of
 * six colors: red (r), orange (o), yellow (y), green (g), blue (b), and violet
 * (v). Starting at a red waypoint, what distance would the program cause the
 * robot to travel?</p>
 * <p><a href="https://adventofcode.com/2026/day/2">2026 Day 2</a></p>
 */
public class Day02 extends AbstractProblem<String, Number> {

    Map<Character, Integer> waypoints = Map.of(
            'r', 6,
            'o', 1,
            'y', 2,
            'g', 3,
            'b', 4,
            'v', 5);

    void main() {
        new Day02().setAndSolve(Util.readLine(2026, 2));
    }

    @Override
    protected Number solve1() {
        int totalSteps = 0;
        int position = 6;
        for (char c : input.toCharArray()) {
            int target = waypoints.get(c);
            int steps = (target - position + 6) % 6;
            if (steps == 0) steps = 6;
            totalSteps += steps;
            position = target;
        }
        return totalSteps;
    }

    @Override
    public Number solve2() {
        List<Character> instructions = new ArrayList<>();
        for (char c : input.toCharArray()) {
            instructions.add(c);
        }
        instructions.sort((c1, c2) -> Integer.compare(waypoints.get(c2), waypoints.get(c1)));
        StringBuilder path = new StringBuilder();
        for (char c : instructions) {
            path.append(c);
        }
        input = path.toString();
        return solve1();
    }
}
