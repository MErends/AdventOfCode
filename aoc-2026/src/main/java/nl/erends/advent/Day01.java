package nl.erends.advent;

import nl.erends.advent.util.AbstractProblem;
import nl.erends.advent.util.Util;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <h1>--- Day 1: Dusty Shed ---</h1>
 * <p>All of the crates, tanks, boxes, and bins are labeled with the ID number
 * of the type of thing they contain. The Elves have even found a list of each
 * container's ID number for you to reference. What do you get if you multiply
 * together the three IDs which appear most often?</p>
 * <p><a href="https://adventofcode.com/2026/day/1">2026 Day 1</a></p>
 */
public class Day01 extends AbstractProblem<List<Integer>, Number> {

    void main() {
        new Day01().setAndSolve(Util.readIntegers(2026, 1));
    }

    @Override
    protected Number solve1() {
        return solve((e1, e2) -> Integer.compare(e2.getValue(), e1.getValue()));
    }

    @Override
    public Number solve2() {
        return solve(Comparator.comparingInt(Map.Entry::getValue));
    }

    private int solve(Comparator<? super Map.Entry<Integer, Integer>> order) {
        Map<Integer, Integer> countMap = new HashMap<>();
        for (int id : input) {
            int count = countMap.computeIfAbsent(id, (_ -> 0));
            countMap.put(id, count + 1);
        }
         return countMap.entrySet().stream()
                 .sorted(order)
                 .limit(3)
                 .mapToInt(Map.Entry::getKey)
                 .reduce(1, (i1, i2) -> i1 * i2);
    }
}
