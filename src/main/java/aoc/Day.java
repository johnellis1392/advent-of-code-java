package aoc;

public interface Day<Output> {
    void parse(String input);
    Output part1();
    Output part2();
}
