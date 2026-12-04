package gf.aoc.twentysix;

import java.util.*;

public class Day4 implements Day {
    char[] alphabet = new char[]{'r','o','y','g','b','v'};

    static long calls = 0;

    @Override
    public String processPart1(String input) {
        var barcodes = input.split("\\n");
        var list = new ArrayList<Integer>();
        for(var barcode : barcodes){
            var shortestPattern = "";
            if(barcode.contains("?")){
                var result = fillQuestionMarkEfficently(barcode);
                shortestPattern = result.pattern;
                System.out.println(barcode +" leads to filled:" + result.newWord + " with pattern:" + result.pattern);
            } else {
                shortestPattern = findShortestPattern(barcode);
            }
            System.out.println(barcode + " has shortestpattern:" + shortestPattern + " with length:" + shortestPattern.length());
            list.add(shortestPattern.length());
        }
        return list.stream().mapToInt(Integer::intValue).sum() + "";
    }

    @Override
    public String processPart2(String Input) {
        var inputWithoutNewLines = Input.replace("\n", "");
        return this.shortestPossiblePatternLength(inputWithoutNewLines) + "";
    }

    public String findShortestPattern(String barcode){
        StringBuilder pattern = new StringBuilder();
        for(var character : barcode.toCharArray()){
            pattern.append(character);
            if(patternFitsString(barcode, pattern.toString())){
                return pattern.toString();
            }
        }
        return barcode;
    }

    public QuestionMarkResult fillQuestionMarkEfficently(String barcode){
        int pos = barcode.indexOf('?');

        if (pos == -1) {
            var result = new QuestionMarkResult(
                    barcode,
                    findShortestPattern(barcode)
            );
            return result;
        }

        var chars = barcode.toCharArray();
        var filteredAlphabet = getOverlap(chars, alphabet);

        if(filteredAlphabet.isEmpty()){
            filteredAlphabet = List.of(alphabet[0]);
        }

        String shortestPattern = null;
        String bestWord = null;
        for (char letter : filteredAlphabet) {
            String newWord = createNewWord(barcode, pos, letter);
            QuestionMarkResult result = fillQuestionMarkEfficently(newWord);

            if (shortestPattern == null || result.pattern.length() <= shortestPattern.length()) {
                shortestPattern = result.pattern;
                bestWord = result.newWord();
            }
        }

        return new QuestionMarkResult(bestWord, shortestPattern);
    }

    private int shortestPossiblePatternLength(String barcode) {

        for (int period = 1; period <= barcode.length(); period++) {
            if (canHavePeriod(barcode, period)) {
                return period;
            }
        }

        return barcode.length();
    }

    private boolean canHavePeriod(String barcode, int period) {

        char[] pattern = new char[period];
        Arrays.fill(pattern, '?');

        for (int i = 0; i < barcode.length(); i++) {

            char current = barcode.charAt(i);

            if (current == '?') {
                continue;
            }

            int patternIndex = i % period;

            if (pattern[patternIndex] == '?') {
                pattern[patternIndex] = current;
            }
            else if (pattern[patternIndex] != current) {
                return false;
            }
        }

        return true;
    }

    private List<Character> getOverlap(char[] list1, char[] list2){
        Set<Character> set = new HashSet<>();
        for (char c : list1) {
            set.add(c);
        }

        List<Character> overlap = new ArrayList<>();
        for (char c : list2) {
            if (set.contains(c)) {
                overlap.add(c);
            }
        }

        return overlap;
    }

    private String createNewWord(String oldWord, int index, char newChar){
        var newCharArray = oldWord.toCharArray();
        newCharArray[index] = newChar;
        return new String(newCharArray);
    }

    private boolean patternFitsString(String wordToCheck, String pattern){
        var patternLength = pattern.length();
        var wordLength = wordToCheck.length();
        for(var i = 0; i < wordToCheck.length(); i++){
            if((patternLength + i) <= wordLength) {
                var subSet = wordToCheck.substring(i, i + pattern.length());
                if (!subSet.equals(pattern)){
                    return false;
                }

                i += subSet.length()-1;
            }else {
                var subSet = wordToCheck.substring(i);
                var subSetOfPattern = pattern.substring(0, subSet.length());
                if (!subSet.equals(subSetOfPattern)) {
                    return false;
                }

                return true;
            }
        }

        return true;
    }

    record QuestionMarkResult(String newWord, String pattern){
    }
}
