package gf.aoc.twentysix;

import gf.aoc.twentysix.Day5.Day5;

public class Main {
    static void main() {
        Day day;
        var input = "[6] [oct] [*5] [0->3] [1->9] [*9] [bksp] [/2] [9]";

        day = new Day5();

        var result = day.processPart1(input);
        var result2 = day.processPart2(input);

        System.out.println("Part 1 "+result);
        System.out.println("Part 2 "+result2);
    }
}
