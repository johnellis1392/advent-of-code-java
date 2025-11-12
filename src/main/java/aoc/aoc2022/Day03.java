package aoc.aoc2022;

import aoc.Day;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class Day03 implements Day<Integer> {
    private List<String> input;

    @Override
    public void parse(final String s) {
        this.input = Arrays.stream(s.trim().split("\n"))
            .map(String::trim)
            .toList();
    }

    public static Integer priority(final Character c) {
        if ('a' <= c && c <= 'z') {
            return c - 'a' + 1;
        } else if ('A' <= c && c <= 'Z') {
            return c - 'A' + 27;
        } else {
            return 0;
        }
    }

    public Integer process(final String rucksack) {
        var s1 = new HashSet<Character>() {{
            for (var c : rucksack.substring(0, rucksack.length() / 2).toCharArray())
                this.add(Character.valueOf(c));
        }};

        var s2 = new HashSet<Character>() {{
            for (var c : rucksack.substring(rucksack.length() / 2, rucksack.length()).toCharArray())
                this.add(Character.valueOf(c));
        }};

        s1.retainAll(s2);
        if (s1.isEmpty()) return 0;
        else return priority(s1.stream().findFirst().get());
    }

    public static Set<Character> toSet(final String s) {
        return new HashSet<>() {{
            for (var c : s.toCharArray())
                this.add(Character.valueOf(c));
        }};
    }

    public Integer process2(final List<String> arr) {
        var set = toSet(arr.get(0));
        for (int i = 1; i < arr.size(); i++)
            set.retainAll(toSet(arr.get(i)));
        if (set.isEmpty()) return 0;
        else return priority(set.stream().findFirst().get());
    }

    public List<List<String>> partition(
        final List<String> list,
        final Integer n
    ) {
        var result = new ArrayList<List<String>>();
        for (var i = 0; i < list.size(); i += n) {
            var temp = new ArrayList<String>();
            for (var j = 0; j < n; j++) {
                temp.add(list.get(i + j));
            }
            result.add(new ArrayList<>() {{
                this.addAll(temp);
            }});
            temp.clear();
        }
        return result;
    }

    @Override
    public Integer part1() {
        return this.input.stream()
            .map(this::process)
            .reduce(Math::addExact)
            .orElseThrow();
    }

    @Override
    public Integer part2() {
        return partition(this.input, 3)
            .stream()
            .map(this::process2)
            .reduce(Math::addExact)
            .orElseThrow();
    }
}
