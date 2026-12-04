package gf.aoc.twentysix.day3;

import gf.aoc.twentysix.Day;
import lombok.Builder;
import lombok.Getter;
import lombok.Singular;

import java.util.*;
import java.util.stream.Collectors;

public class Day3_part1 implements Day {

    public String processPart1(String input) {
        var charGrid = new CharGrid(input);
        return charGrid.getFullSquares().size() + "";
    }

    public String processPart2(String Input) {
        return null;
    }

    class CharGrid {
        char[][] grid;
        ArrayList<Line> treeLines = new ArrayList<Line>();
        public CharGrid(String input){
            var lines = input.split("\\n");
            grid = new char[lines[0].length()][lines.length];
            var x = 0;
            var y = 0;
            for(var line : lines){
                var treePointsInLine = new ArrayList<TreePoint>();
                for(var character : line.toCharArray()){
                    grid[x][y] = character;
                    if(character == '#'){
                        var treePoint = new TreePoint(x,y);

                        if(treePointsInLine.isEmpty()){
                            treePointsInLine.add(treePoint);
                        }else {

                            for (TreePoint existingTreePoint : treePointsInLine) {
                                treeLines.add(Line.builder()
                                        .leftPoint(existingTreePoint)
                                        .rightPoint(treePoint)
                                        .lineLength(existingTreePoint.getDistanceToPoint(treePoint))
                                        .build());
                            }
                            treePointsInLine.add(treePoint);
                        }
                    }
                    x += 1;

                }
                y += 1;
                x = 0;
            }
        }

        public List<PossibleSquare> getFullSquares() {
            Map<Integer, List<Line>> bySizes =
                    this.treeLines.stream()
                            .collect(Collectors.groupingBy(Line::getLineLength));

            List<PossibleSquare> actualSquare = new ArrayList<>();
            for(Map.Entry<Integer, List<Line>> bySize : bySizes.entrySet()){
                if(bySize.getValue().size() <= 1){
                    continue;
                }

                List<Line> lines = bySize
                        .getValue()
                        .stream()
                        .sorted(Comparator.comparingInt(line -> line.getLeftPoint().y()))
                        .toList();
                List<Line> checkedLines = new ArrayList<>();
                for(Line line : lines){
                    checkedLines.add(line);

                    if(checkedLines.size() == 1){
                        continue;
                    }

                    for(var checked : checkedLines){
                        if(line.isAlignedWith(checked)){
                            actualSquare.add(PossibleSquare.builder()
                                    .point(line.leftPoint)
                                    .point(line.rightPoint)
                                    .point(checked.leftPoint)
                                    .point(checked.rightPoint)
                                    .squareSize(line.lineLength).build());
                        }
                    }
                }
            }

            System.out.println("Actual squares: " + actualSquare);
            return actualSquare.stream().distinct().toList();
        }
    }

}

@Builder
@Getter
class Line {
    TreePoint leftPoint;
    TreePoint rightPoint;
    int lineLength;

    public int dx() {
        return rightPoint.x() - leftPoint.x();
    }

    public int dy() {
        return rightPoint.y() - leftPoint.y();
    }

    public boolean isAlignedWith(Line checked) {
        return checked.leftPoint.x() == this.leftPoint.x() &&
                this.lineLength == this.leftPoint.getDistanceToPoint(checked.leftPoint);
    }

    public boolean formsSquareWith(Line other) {

        if (this.anyPointsOverlapping(other))
            return false;

        // same side length
        if (Double.compare(this.lineLength, other.lineLength) != 0)
            return false;

        // parallel vectors
        boolean parallel =
                this.dx() * other.dy() -
                        this.dy() * other.dx() == 0;

        if (!parallel)
            return false;

        // vector between corresponding endpoints
        int sideDx = other.leftPoint.x() - this.leftPoint.x();
        int sideDy = other.leftPoint.y() - this.leftPoint.y();

        double sideLength =
                Math.sqrt(sideDx * sideDx + sideDy * sideDy);

        return Double.compare(sideLength, this.lineLength) == 0;
    }

    public boolean anyPointsOverlapping(Line other){
        return this.leftPoint.equals(other.leftPoint) ||
                this.leftPoint.equals(other.rightPoint) ||
                this.rightPoint.equals(other.leftPoint) ||
                this.rightPoint.equals(other.rightPoint);
    }


}

@Getter
@Builder
class PossibleSquare {
    @Singular("point")
    private List<TreePoint> points;
    public int squareSize = -1;

    public String toString(int xWidth, int yHeight) {
        StringBuilder sb = new StringBuilder();

        for (int y = 0; y < yHeight; y++) {
            for (int x = 0; x < xWidth; x++) {
                sb.append(points.contains(new TreePoint(x, y)) ? '#' : '.');
            }
            sb.append('\n');
        }

        return sb.toString();
    }


    @Override
    public int hashCode(){
        var hashOfPoints = (Integer) this.points.stream().mapToInt(TreePoint::hashCode).sum();
        return hashOfPoints + this.squareSize;
    }

    @Override
    public boolean equals(Object obj){
        return this.hashCode() == obj.hashCode();
    }
}

record TreePoint(int x, int y){
    public int getEcludialDistance(TreePoint other){
        return (int) Math.hypot(
                x - other.x(),
                y - other.y()
        );
    }
    public int getDistanceToPoint(TreePoint point){
        if(this.x == point.x){
            return Math.abs(this.y - point.y);
        }

        if(this.y == point.y){
            return Math.abs(this.x - point.x);
        }

        throw new IllegalArgumentException("both x and y do not match, no square");
    }

    @Override
    public String toString() {
        return "TreePoint{" +
                "x=" + x +
                ", y=" + y +
                '}';
    }

    @Override
    public int hashCode(){
        return this.x*11 + this.y*35;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        TreePoint treePoint = (TreePoint) obj;
        return x == treePoint.x && y == treePoint.y;
    }
}
