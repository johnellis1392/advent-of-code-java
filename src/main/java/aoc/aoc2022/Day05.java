package aoc.aoc2022;

import aoc.Day;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Stack;
import java.util.regex.Pattern;

public class Day05 implements Day<String> {
    private Headers headers;
    private List<Move> moves;

    public static class Headers {
        public final Integer size;
        public ArrayList<Stack<String>> headers;

        public Headers(ArrayList<Stack<String>> headers) {
            this.headers = headers;
            this.size = headers.size();
        }

        // Implementation for part 1
        public void processMove_part1(final Move move) {
            for (int i = 0; i < move.n; i++) {
                var v = this.headers.get(move.from - 1).pop();
                this.headers.get(move.to - 1).push(v);
            }
        }

        // Implementation for part 2
        public void processMove(final Move move) {
            var stack = new Stack<String>();
            for (int i = 0; i < move.n; i++) {
                var v = this.headers.get(move.from - 1).pop();
                stack.push(v);
            }
            while (!stack.isEmpty()) {
                this.headers.get(move.to - 1).push(stack.pop());
            }
        }
    }

    public record Move(
        Integer n,
        Integer from,
        Integer to
    ) {
    }

    public Move parseMove(final String s) {
        var pattern = Pattern.compile("^move (\\d+) from (\\d+) to (\\d+)$");
        var matcher = pattern.matcher(s.trim());
        return new Move(
            Integer.parseInt(matcher.group(1)),
            Integer.parseInt(matcher.group(2)),
            Integer.parseInt(matcher.group(3))
        );
    }

    public Headers processHeaders(List<String> lines) {
        var stack = new Stack<String>();
        lines.reversed().forEach(stack::push);
        var headerConfig = stack.pop();
        var matches = headerConfig.split("\\s+", 0);
        var n = matches.length - 1;

        var headers = new ArrayList<Stack<String>>();
        for (int i = 0; i < n; i++) headers.add(new Stack<>());

        while (!stack.isEmpty()) {
            var s = stack.pop();
            for (int i = 0; i < n; i++) {
                var ss = s.substring(i * 4 + 1, i * 4 + 2).trim();
                if (!ss.isEmpty()) headers.get(i).push(ss);
            }
        }

        return new Headers(headers);
    }

    @Override
    public void parse(final String s) {
        var sections = s.split("\n\n");
        var headerString = sections[0];
        var moveString = sections[1];
        this.headers = this.processHeaders(Arrays.asList(headerString.trim().split("\n")));
        this.moves = Arrays.stream(moveString.trim().split("\n"))
            .map(this::parseMove)
            .toList();
    }

    @Override
    public String part1() {
        for (var move : this.moves) {
            headers.processMove(move);
        }

        var sb = new StringBuilder();
        for (var stack : headers.headers) {
            sb.append(stack.peek());
        }
        return sb.toString();
    }

    @Override
    public String part2() {
        return "";
    }
}
