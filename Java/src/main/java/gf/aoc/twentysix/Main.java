package gf.aoc.twentysix;

public class Main {
    static void main() {
        Day day;
        var input = "#.###\n" +
                ".##.#\n" +
                "##.##\n" +
                ".#.#.\n" +
                ".##.#";

        day = new Day3_part2();

        var result = day.processPart1(input);

        var result2 = day.processPart2(input);

        System.out.println("Part 1 "+result);
        System.out.println("Part 2 "+result2);
    }
}
