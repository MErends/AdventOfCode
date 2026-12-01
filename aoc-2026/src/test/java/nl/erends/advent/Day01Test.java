package nl.erends.advent;

import nl.erends.advent.util.Util;
import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.CoreMatchers.is;

class Day01Test {

    @Test
    void day01Test() {
        Day01 problem = new Day01();
        problem.setInput(Util.readIntegers(2026, 1, 1));
        assertThat(problem.solve1(), is(186276));
        assertThat(problem.solve2(), is(193050));
    }
}
