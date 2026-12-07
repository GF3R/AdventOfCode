package gf.aoc.twentysix.tests;

import gf.aoc.twentysix.Day5.Day5;
import gf.aoc.twentysix.Day5.FMType;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.Assert.*;

public class Day5Tests {



    @ParameterizedTest
    @CsvSource({"[9],append,9,", "[*9],multiply,9,", "[/9],divide,9,", "[1->9],replaceAwithB,1,9", "[oct],octal,,", "[bksp],bksp,,"})
    void parsesInputCorrectly(String input, FMType expectedType, Integer expectedDigit, Integer expectedSecondDigit) {
        Day5 day5 = new Day5();
        var fmi = day5.parseInstructions(input).getFirst();
        assertSame(fmi.getType(), expectedType);
        assertSame(fmi.getDigit(), expectedDigit);
        assertSame(fmi.getSecondDigit(), expectedSecondDigit);
    }

    @ParameterizedTest
    @CsvSource({"[9],0,9", "[*9],9,81", "[/9],9,1", "[1->9],111,999", "[oct],123,173", "[bksp],26,2"})
    void appliesFmiCorrectly(String input, Integer inputNumber, Integer outputNumber) {
        Day5 day5 = new Day5();
        var fmi = day5.parseInstructions(input).getFirst();
        var output = fmi.apply(inputNumber);
        assertEquals(outputNumber, output);
    }
}
