package nl.erends.advent;

import nl.erends.advent.util.Util;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

class Day03Test {

    @ParameterizedTest
    @CsvSource({
            "1, 1",
            "2, 1",
            "3, 1",
            "4, 1",
            "5, 2",
            "6, 2",
            "7, 2",
            "8, 2",
            "9, 5",
            "10, 30"
    })
    void day03Test1(int testcase, int result) {
        Day03 problem = new Day03();
        problem.setInput(Util.readInput(2026, 3, testcase));
        assertThat(problem.solve1(), is(result));
    }

    @ParameterizedTest
    @CsvSource({
            "11, 1",
            "12, 1",
            "13, 1",
            "14, 1",
            "15, 6",
            "16, 6",
            "17, 5",
            "18, 196"
    })
    void day03Test2(int testcase, int result) {
        Day03 problem = new Day03();
        problem.setInput(Util.readInput(2026, 3, testcase));
        assertThat(problem.solve2(), is(result));
    }
}
