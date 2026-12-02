package nl.erends.advent;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

class Day02Test {

    @ParameterizedTest
    @CsvSource({
            "obbvb, 16",
            "roygbv, 11",
            "vbgyor, 30",
            "vvvvvv, 35"
    })
    void day02Test1(String input, int result) {
        Day02 problem = new Day02();
        problem.setInput(input);
        assertThat(problem.solve1(), is(result));
    }

    @ParameterizedTest
    @CsvSource({
            "rybryb, 32",
            "vrvbvg, 33",
            "groovyyoyo, 55",
            "roygbvroygbvroygbv, 103"
    })
    void day02Test2(String input, int result) {
        Day02 problem = new Day02();
        problem.setInput(input);
        assertThat(problem.solve2(), is(result));
    }
}
