package aoc.aoc2022;

import aoc.Day;

import java.util.Arrays;
import java.util.List;

public class Day02 implements Day<Integer> {
    private List<M> input;

    public final Integer win = 6;
    public final Integer loss = 0;
    public final Integer draw = 3;
    public final Integer rock = 1;
    public final Integer paper = 2;
    public final Integer scissors = 3;

    public enum T {A, B, C, X, Y, Z} // Type

    public enum O {W, L, D} // Outcome

    public class M { // Move
        public T o;
        public T p;

        public M(T o, T p) {
            this.o = o;
            this.p = p;
        }

        public Integer play() {
            if (o.equals(T.A) && p.equals(T.X)) return draw + rock;
            else if (o.equals(T.A) && p.equals(T.Y)) return win + paper;
            else if (o.equals(T.A) && p.equals(T.Z)) return loss + scissors;
            else if (o.equals(T.B) && p.equals(T.X)) return loss + rock;
            else if (o.equals(T.B) && p.equals(T.Y)) return draw + paper;
            else if (o.equals(T.B) && p.equals(T.Z)) return win + scissors;
            else if (o.equals(T.C) && p.equals(T.X)) return win + rock;
            else if (o.equals(T.C) && p.equals(T.Y)) return loss + paper;
            else if (o.equals(T.C) && p.equals(T.Z)) return draw + scissors;
            else return 0;
        }

        @Override
        public String toString() {
            return String.format("M(o=%s, p=%s)", this.o, this.p);
        }
    }

    public T move(Character c) {
        return switch (c) {
            case 'A' -> T.A;
            case 'B' -> T.B;
            case 'C' -> T.C;
            case 'X' -> T.X;
            case 'Y' -> T.Y;
            case 'Z' -> T.Z;
            default -> null;
        };
    }

    @Override
    public void parse(final String s) {
        this.input = Arrays.stream(s.trim().split("\n"))
            .map(line -> new M(move(line.charAt(0)), move(line.charAt(2))))
            .toList();
    }

    @Override
    public Integer part1() {
        return this.input.stream()
            .map(M::play)
            .reduce(0, Integer::sum);
    }

    @Override
    public Integer part2() {
        return 0;
    }
}
