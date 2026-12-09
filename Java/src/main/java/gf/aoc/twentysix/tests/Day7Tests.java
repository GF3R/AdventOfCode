package gf.aoc.twentysix.tests;

import gf.aoc.twentysix.Day7.Instruction;
import gf.aoc.twentysix.Day7.InstructionType;
import org.junit.Assert;
import org.junit.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class Day7Tests {

    /*
    A is at 10606,13707
B is +17,-161 from A
C is -91,+60 from D
E is at 10379,13888
G is +0,-0 from H
SHOVEL is between F and C
F is at 9960,13817
D is between E and B
     */
    @ParameterizedTest
    @CsvSource({"'A is at 10606,13707',at", "'B is +17,-161 from A',from", "'C is -91,+60 from D',from", "'E is at 10379,13888',at", "'G is +0,-0 from H',from", "'SHOVEL is between F and C',between", "'F is at 9960,13817',at", "'D is between E and B',between"})
    public void CanParseCorrectly(String line, InstructionType expected){
        var instruction = new Instruction(line);
        assertEquals(expected, instruction.getType());
    }

    @Test
    public void EachStepIsCalculatedCorrectly(){
        var input = "A is at 10606,13707\n" +
                "B is +17,-161 from A\n" +
                "C is -91,+60 from D\n" +
                "E is at 10379,13888\n" +
                "G is +0,-0 from H\n" +
                "SHOVEL is between F and C\n" +
                "F is at 9960,13817\n" +
                "D is between E and B";
        var lines = input.split("\\n");
        var instructions = new ArrayList<Instruction>();
        for(var line : lines) {
            var newInstruction = new Instruction(line);
            instructions.add(newInstruction);
        }

        var A = instructions.stream().filter(i -> i.getIdentifier().equals("A")).findFirst().get();
        var B = instructions.stream().filter(i -> i.getIdentifier().equals("B")).findFirst().get();
        B.solveLocation(List.of(A));

        Assert.assertEquals(10623, B.getX().intValue());
        Assert.assertEquals(13546, B.getY().intValue());

        var E = instructions.stream().filter(i -> i.getIdentifier().equals("E")).findFirst().get();
        var D = instructions.stream().filter(i -> i.getIdentifier().equals("D")).findFirst().get();
        D.solveLocation(List.of(E, B));

        Assert.assertEquals(10501, D.getX().intValue());
        Assert.assertEquals(13717, D.getY().intValue());

        var C = instructions.stream().filter(i -> i.getIdentifier().equals("C")).findFirst().get();
        C.solveLocation(List.of(D));

        Assert.assertEquals(10410, C.getX().intValue());
        Assert.assertEquals(13777, C.getY().intValue());

        var F = instructions.stream().filter(i -> i.getIdentifier().equals("F")).findFirst().get();

        //9960,13817
        Assert.assertEquals(9960, F.getX().intValue());
        Assert.assertEquals(13817, F.getY().intValue());

        var SHOVEL = instructions.stream().filter(i -> i.getIdentifier().equals("SHOVEL")).findFirst().get();
        SHOVEL.solveLocation(List.of(F, C));

        Assert.assertEquals(10185, SHOVEL.getX().intValue());
        Assert.assertEquals(13797, SHOVEL.getY().intValue());
    }

}
