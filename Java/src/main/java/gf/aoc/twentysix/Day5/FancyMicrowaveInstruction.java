package gf.aoc.twentysix.Day5;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class FancyMicrowaveInstruction {
    // a
    Integer digit;
    // b for [A->B]
    Integer secondDigit;
    FMType type;

    public Integer apply(Integer input) {
        return switch (type) {
            case bksp -> handleBksp(input);
            case append -> handleAppend(input);
            case multiply -> handleMulitply(input);
            case divide -> handleDivide(input);
            case replaceAwithB -> handleReplace(input);
            case octal -> handleOctal(input);
            default -> throw new IllegalArgumentException();
        };
    }

    @Override
    public String toString(){
        return this.type + " :" + this.digit + " :" + this.secondDigit;
    }

    private Integer handleOctal(Integer input) {
        var octal = Integer.toOctalString(input);
        var possibleNewNumber = Integer.parseInt(octal, 10);
        return checkNotexceeding4Digits(possibleNewNumber, input);
    }

    private Integer handleReplace(Integer input) {
        var output = input.toString().replace(this.digit.toString(), this.secondDigit.toString());
        return Integer.parseInt(output);
    }

    private Integer handleDivide(Integer input) {
        if(input == 0){
            return input;
        }

        return input / this.digit;
    }

    private Integer handleMulitply(Integer input) {
        if(input == 0){
            return input;
        }

        var possibleNewNumber = input * this.digit;
        return checkNotexceeding4Digits(possibleNewNumber, input);
    }

    private Integer handleAppend(Integer input) {
        if(input == 0){
            return this.digit;
        }

        var possibleNewNumber = Integer.parseInt(String.valueOf(input) +
                this.digit);

        return checkNotexceeding4Digits(possibleNewNumber, input);
    }

    private Integer handleBksp(Integer input){
        if(input == 0){
            return 0;
        }

        var output = input.toString().replaceFirst(".$","");
        if(output.isEmpty()){
            return 0;
        }

        return Integer.parseInt(output);
    }

    private Integer checkNotexceeding4Digits(Integer possibleNewNumber, Integer input){
        if(possibleNewNumber > 9999)
            return input;

        return possibleNewNumber;
    }
}
