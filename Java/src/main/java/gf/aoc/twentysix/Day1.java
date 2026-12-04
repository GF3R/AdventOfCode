package gf.aoc.twentysix;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class Day1 implements Day  {

    public String processPart1(String input){
        var lines = Arrays.stream(input.split("\n")).map(Integer::parseInt).toList();
        var dict = new HashMap<Integer, AtomicInteger>();
        for (var line : lines){
            if(dict.containsKey(line)){
                dict.get(line).addAndGet(1);
            }else {
                dict.put(line, new AtomicInteger(1));
            }
        }

        var biggest3 = dict.entrySet().stream()
                .sorted(Comparator.comparingInt(e -> - e.getValue().get()))
                .limit(3).map(Map.Entry::getKey).toList();

        var sum = 1;
        for(var big3: biggest3){
            sum *= big3;
        }

        return String.valueOf(sum);
    }

    public String processPart2(String Input){
        var lines = Arrays.stream(Input.split("\n")).map(Integer::parseInt).toList();
        var dict = new HashMap<Integer, AtomicInteger>();
        for (var line : lines){
            if(dict.containsKey(line)){
                dict.get(line).addAndGet(1);
            }else {
                dict.put(line, new AtomicInteger(1));
            }
        }

        var smallest3 = dict.entrySet().stream()
                .sorted(Comparator.comparingInt(e -> e.getValue().get()))
                .limit(3).map(Map.Entry::getKey).toList();

        var sum = 1;
        for(var small3: smallest3){
            sum *= small3;
        }

        return String.valueOf(sum);
    }
}
