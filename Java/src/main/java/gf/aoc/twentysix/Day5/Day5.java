package gf.aoc.twentysix.Day5;

import gf.aoc.twentysix.Day;

import java.security.KeyPair;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Day5 implements Day {

    HashMap<String, Integer> knownNumbers;
    List<FancyMicrowaveInstruction> instructions;

    @Override
    public String processPart1(String input) {
        var instructions = parseInstructions(input);
        var possibleNumbers = this.possibleNumbersWith3Instructions(instructions);

        return IntStream.of(possibleNumbers).sum() + "";
    }

    @Override
    public String processPart2(String input) {
        instructions = parseInstructions(input);
        var possibleNumbers = this.possibleNumbersWithUnlimitedInstructions();

        return IntStream.of(possibleNumbers).sum() + "";
    }

    public int[] possibleNumbersWithUnlimitedInstructions(){
        knownNumbers = new HashMap<>();
        knownNumbers.put("", 0);

        var currentKnownNumbers = 0;
        do {
            currentKnownNumbers = knownNumbers.size();
            var currentList = new ArrayList<>(knownNumbers.values());
            for(var number : currentList) {
                findPossibleSolutions(number);
            }
        } while (currentKnownNumbers != knownNumbers.size());

        return knownNumbers.values().stream().distinct()
                .mapToInt(Integer::intValue)
                .toArray();
    }

    public void findPossibleSolutions(Integer currentNumber){
        for (var instruction : instructions) {
            var newNumber = instruction.apply(currentNumber);
            var newKey = instruction + "" + newNumber;
            if (knownNumbers.containsKey(newKey)) {
                continue;
            }
            knownNumbers.put(newKey, newNumber);
        }
    }


    public int[] possibleNumbersWith3Instructions(List<FancyMicrowaveInstruction> instructions){

        var dict = new Hashtable<Integer, List<FancyMicrowaveInstruction>>();
        for(var instruction0 : instructions){
            for(var instruction1 : instructions){
                for(var instruction2: instructions){
                    var number = 0;
                    number = instruction0.apply(number);
                    number = instruction1.apply(number);
                    number = instruction2.apply(number);
                    if(dict.containsKey(number)){
                        continue;
                    }
                    dict.put(number, List.of(instruction0, instruction1, instruction2));
                }
            }
        }

        for(var element : dict.entrySet()){
            System.out.println("n:" + element.getKey() + ",i:[" + element.getValue().stream().map(FancyMicrowaveInstruction::toString).collect(Collectors.joining("],[ ")) + "]");
        }

        return dict.keySet().stream()
                .mapToInt(Integer::intValue)
                .toArray();
    }


    // [9] [*9] [/2] [1->9] [oct] [bksp]
    public List<FancyMicrowaveInstruction> parseInstructions(String input) {
        List<FancyMicrowaveInstruction> values = new ArrayList<>();

        Matcher matcher = Pattern.compile("\\[(.*?)\\]").matcher(input);
        while (matcher.find()) {
            var found = matcher.group(1);

            if (found.equals("bksp")) {
                values.add(FancyMicrowaveInstruction
                        .builder()
                        .type(FMType.bksp)
                        .build());
                continue;
            }

            if (found.equals("oct")) {
                values.add(FancyMicrowaveInstruction
                        .builder()
                        .type(FMType.octal)
                        .build());
                continue;
            }

            if (found.contains("->")) {
                var numbers = found.split("->");
                values.add(FancyMicrowaveInstruction.builder()
                        .digit(Integer.parseInt(numbers[0]))
                        .secondDigit(Integer.parseInt(numbers[1]))
                        .type(FMType.replaceAwithB)
                        .build());
                continue;
            }


            if (found.contains("/")) {
                var number = found.substring(1);
                values.add(FancyMicrowaveInstruction
                        .builder()
                        .digit(Integer.parseInt(number))
                        .type(FMType.divide)
                        .build());
                continue;
            }

            if (found.contains("*")) {
                var number = found.substring(1);
                values.add(FancyMicrowaveInstruction
                        .builder()
                        .digit(Integer.parseInt(number))
                        .type(FMType.multiply)
                        .build());
                continue;
            }

            values.add(FancyMicrowaveInstruction
                    .builder()
                    .digit(Integer.parseInt(found))
                    .type(FMType.append)
                    .build());
        }
        return values;
    }
}

