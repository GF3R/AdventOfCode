package gf.aoc.twentysix.Day7;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class Instruction {
    private String instruction;
    private Integer x;
    private Integer y;
    private String identifier;
    private String offsetFrom;
    private Instruction instOffsetFrom;
    private Integer xOffset;
    private Integer yOffset;
    private String betweenFirst;
    private String betweenSecond;
    private Instruction instBetweenFirst;
    private Instruction instBetweenSecond;
    private InstructionType type;

    public Instruction(String instruction){
        this.instruction = instruction;
        this.parseInstruction();
    }

    public List<String> identifierNeededToSolve(){
        return switch(this.type){
            case InstructionType.between -> List.of(betweenFirst, betweenSecond);
            case InstructionType.from -> List.of(offsetFrom);
            case InstructionType.at -> List.of();
        };
    }

    public String getCoordinates(){
        return this.x + "," + this.y;
    }

    public void solveLocation(List<Instruction> instructions){
        switch(this.type){
            case from :
                var instr = instructions.getFirst();
                this.instOffsetFrom = instr;
                this.x = instr.getX() + this.xOffset;
                this.y = instr.getY() + this.yOffset;
                break;
            case between:
                var instr0 = instructions.getFirst();
                var instr1 = instructions.get(1);

                this.instBetweenFirst = instr0;
                this.instBetweenSecond = instr1;

                int midX = (instr0.getX() + instr1.getX()) / 2;
                int midY = (instr0.getY() + instr1.getY()) / 2;

                this.x = midX;
                this.y = midY;
        }
    }

    public boolean locationIsKnown(){
        return this.x != null && this.y != null;
    }

    private void parseInstruction(){
        this.identifier = this.instruction.split("is")[0].trim();
        if(instruction.contains("at")){
            this.type = InstructionType.at;
            // this means we have the coordinates within the instruction : F is at 9960,13817
            var numbers = instruction.split("at")[1].split(",");
            this.x = Integer.parseInt(numbers[0].trim());
            this.y = Integer.parseInt(numbers[1].trim());
        }else if(instruction.contains("from")){
            this.type = InstructionType.from;
            var importantParts = instruction.split("is")[1].split("from");
            this.offsetFrom = importantParts[1].trim();
            var numbers = importantParts[0].split(",");
            this.xOffset = Integer.parseInt(numbers[0].trim());
            this.yOffset = Integer.parseInt(numbers[1].trim());
        }else if(instruction.contains("between")){
            this.type = InstructionType.between;
            var importantParts = instruction.split("between")[1].split("and");
            this.betweenFirst = importantParts[0].trim();
            this.betweenSecond = importantParts[1].trim();
        }
    }
}
