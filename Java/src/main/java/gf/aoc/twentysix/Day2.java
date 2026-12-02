package gf.aoc.twentysix;
import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.Collectors;

public class Day2 implements Day {
    public static String Pattern = "roygbv";

    public String ProcessPart1(String Input) {
        var currentColor = new Color('r');
        Integer distanceTraveled = 0;

        for(char nextColor : Input.toCharArray()){
            distanceTraveled += currentColor.getDistance(nextColor);
            currentColor = new Color(nextColor);
        }

        return distanceTraveled.toString();
    }

    public String ProcessPart2(String Input) {
        var maximisedInput = rerangeAndMaximise(Input);
        String maximisedInputAsString = Arrays.stream(maximisedInput)
                .map(String::valueOf)
                .collect(Collectors.joining());
        var maxdist = this.ProcessPart1(maximisedInputAsString);
        return maximisedInputAsString + " " + maxdist;
    }

    private Character[] rerangeAndMaximise(String input){
        String pattern = "rvbgyo"; // reversed, but kept "r" in first place, as it is the start. Signifying the cost for each index.

        Character[] chars = input.chars()
                .mapToObj(c -> (char) c)
                .toArray(Character[]::new);

        Arrays.sort(chars,
                Comparator.comparingInt(pattern::indexOf));

        return chars;

    }

    class Color {
        char colorName;
        Integer indexOfColorName;

        public Color(char colorName){
            this.colorName = colorName;
            this.indexOfColorName = Pattern.indexOf(colorName);
        }

        public Integer getDistance(char color){
            if(color == this.colorName){
                return 6;
            }

            var indexOfSearchedColor = Pattern.indexOf(color);
            if(indexOfSearchedColor < this.indexOfColorName){
                return 6 - Math.abs(this.indexOfColorName - indexOfSearchedColor);
            }
            return indexOfSearchedColor - this.indexOfColorName;
        }
    }
}



