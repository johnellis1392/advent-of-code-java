package aoc.aoc2022;

import aoc.Day;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

public class Day04 implements Day<Long> {
    private List<Tuple<Range>> input;

    public record Range(int start, int end) {
        public boolean encloses(final Range r) {
            return this.start <= r.start && r.end <= this.end;
        }

        public boolean overlaps(final Range r) {
            return this.start <= r.start && r.start <= this.end
                || this.start <= r.end && r.end <= this.end;
        }
    }

    public record Tuple<A>(A left, A right) {
    }

    public Tuple<Range> parseRanges(final String s) {
        var pattern = Pattern.compile("^(\\d+)-(\\d+),(\\d+)-(\\d+)$");
        var matcher = pattern.matcher(s.trim());
        return new Tuple<>(
            new Range(
                Integer.parseInt(matcher.group(1)),
                Integer.parseInt(matcher.group(2))
            ),
            new Range(
                Integer.parseInt(matcher.group(3)),
                Integer.parseInt(matcher.group(4))
            )
        );
    }

    public void parse(final String s) {
        this.input = Arrays.stream(s.trim().split("\n"))
            .map(this::parseRanges)
            .toList();
    }

    @Override
    public Long part1() {
        return this.input.stream()
            .filter(t -> t.left.encloses(t.right) || t.right.encloses(t.left))
            .count();
    }

    @Override
    public Long part2() {
        return this.input.stream()
            .filter(t -> t.left.overlaps(t.right) || t.right.overlaps(t.left))
            .count();
    }

}
