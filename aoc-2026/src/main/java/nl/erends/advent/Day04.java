package nl.erends.advent;

import nl.erends.advent.util.AbstractProblem;
import nl.erends.advent.util.Util;

import java.util.ArrayList;
import java.util.List;

/**
 * <h1>--- Day 4: Perilous Pier ---</h1>
 * <p>The ever-growing train slowly rolls to a stop near an array of shipping
 * containers at the top secret North Pole port. You'll need to repair the
 * shipping container barcodes before you can track down the parabolas. You go
 * to make a list of all of the existing barcodes, but one of the Elves seems to
 * have anticipated this situation and has already put together the list.
 * However, none of the barcodes are in good condition, and parts of the
 * barcodes can't be read at all; whenever a color can't be determined, a
 * question mark (?) is given instead.Figure out the fewest number of
 * instructions required to reprint each barcode in the list.</p>
 * <p><a href="https://adventofcode.com/2026/day/4">2026 Day 4</a></p>
 */
public class Day04 extends AbstractProblem<List<String>, Integer> {

    void main() {
        new Day04().setAndSolve(Util.readInput(2026, 4));
    }

    @Override
    protected Integer solve1() {
        int numInstructions = 0;
        for (String line : input) {
            numInstructions += minimalInstructions(line);
        }
        return numInstructions;
    }

    @Override
    public Integer solve2() {
        String barcode = String.join("", input);
        return minimalInstructions(barcode);
    }

    private int minimalInstructions(String line) {
        for (int length = 1; length < line.length(); length++) {
            if (fitsLength(line, length)) {
                return length;
            }
        }
        return line.length();
    }

    private boolean fitsLength(String line, int length) {
        List<String> subLines = new ArrayList<>();
        while (line.length() > length) {
            subLines.add(line.substring(0, length));
            line = line.substring(length);
        }
        subLines.add(line);
        char[] instruction = new char[length];
        for (String subLine : subLines) {
            if (!fitsInstruction(subLine, instruction)) {
                return false;
            }
        }
        return true;
    }

    private boolean fitsInstruction(String subLine, char[] instruction) {
        for (int position = 0; position < subLine.length(); position++) {
            if (instruction[position] != '\0'
                    && subLine.charAt(position) != '?'
                    && instruction[position] != subLine.charAt(position)) {
                return false;
            }
            if (subLine.charAt(position) != '?') {
                instruction[position] = subLine.charAt(position);
            }
        }
        return true;
    }
}
