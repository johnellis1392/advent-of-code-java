package aoc.aoc2022;

import aoc.Day;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Day01 implements Day<Integer> {
    private List<List<Integer>> input;

    @Override
    public void parse(final String s) {
        this.input = Arrays.stream(s.trim().split("\n\n"))
            .map(line ->
                Arrays.stream(line.split("\n"))
                    .map(it -> Integer.parseInt(it.trim()))
                    .toList())
            .toList();
    }

    @Override
    public Integer part1() {
        return this.input.stream()
            .map(group -> group.stream().reduce(0, Integer::sum))
            .reduce(Math::max)
            .orElseThrow();
    }

    @Override
    public Integer part2() {
        return this.input.stream()
            .map(group -> group.stream().reduce(0, Integer::sum))
            .sorted(Comparator.reverseOrder())
            .limit(3)
            .reduce(0, Integer::sum);
    }
}
