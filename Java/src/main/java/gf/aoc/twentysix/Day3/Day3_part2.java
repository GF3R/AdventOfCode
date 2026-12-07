package gf.aoc.twentysix.Day3;
import gf.aoc.twentysix.Day;
import lombok.Builder;
import lombok.Getter;

import java.util.*;
import java.util.stream.Collectors;

public class Day3_part2 implements Day {
    @Override
    public String processPart2(String Input) {
        var grid = new CharGrid(Input);
        var squares = grid.getFullSquares();
        for(var square : squares){
            System.out.println(square.toString(Input.split("\\n").length, Input.split("\\n")[0].length()));
        }
        return squares.size() + "";
    }

    @Override
    public String processPart1(String input) {
        return "";
    }

    class CharGrid {
        char[][] grid;
        ArrayList<Line> treeLines;
        public CharGrid(String input) {
            var lines = input.split("\\n");
            grid = new char[lines[0].length()][lines.length];
            var x = 0;
            var y = 0;
            var knownPoints = new ArrayList<TreePoint>();
            treeLines = new ArrayList<>();

            for (var line : lines) {
                for (var character : line.toCharArray()) {
                    grid[x][y] = character;
                    if (character == '#') {
                        var newPoint = new TreePoint(x, y);
                        if (!knownPoints.isEmpty()) {
                            for(var point : knownPoints){
                                var newLine = Line.builder()
                                        .leftPoint(point)
                                        .rightPoint(newPoint)
                                        .lineLength(point.getEcludialDistance(newPoint))
                                        .build();
                                if(!treeLines.contains(newLine)) {
                                    treeLines.add(newLine);
                                }
                            }
                        }
                        knownPoints.add(newPoint);
                    }
                    x += 1;
                }
                y += 1;
                x = 0;
            }

        }

        public List<PossibleSquareWithLines> getFullSquares() {
            Map<Integer, List<Line>> bySizes =
                    this.treeLines.stream().collect(Collectors.groupingBy(Line::getLineLength));

            List<PossibleSquareWithLines> actualSquare = new ArrayList<>();
            for (Map.Entry<Integer, List<Line>> bySize : bySizes.entrySet()) {
                if (bySize.getValue().size() <= 1) {
                    continue;
                }

                List<Line> lines = bySize
                        .getValue()
                        .stream()
                        .sorted(Comparator.comparingInt(line -> line.getLeftPoint().y()))
                        .toList();
                List<Line> checkedLines = new ArrayList<>();
                for (Line line : lines) {
                    checkedLines.add(line);

                    if (checkedLines.size() == 1) {
                        continue;
                    }

                    for (var checked : checkedLines) {
                        if (line.formsSquareWith(checked)) {
                            var square = PossibleSquareWithLines.builder().LineOne(checked).LineTwo(line).squareSize(line.lineLength).build();
                            if(square.isSquare()) {
                                actualSquare.add(square);
                            }
                        }
                    }
                }
            }

            return actualSquare.stream().distinct().toList();
        }
    }
}

@Getter
@Builder
class PossibleSquareWithLines {
    public Line LineOne;
    public Line LineTwo;
    public int squareSize = -1;

    @Override
    public int hashCode(){
        var hash = LineOne.leftPoint.hashCode();
        hash += LineOne.rightPoint.hashCode();
        hash += LineTwo.leftPoint.hashCode();
        hash += LineTwo.rightPoint.hashCode();
        return hash + this.squareSize;
    }

    @Override
    public boolean equals(Object obj){
        return this.hashCode() == obj.hashCode();
    }

    public String toString(int maxX, int maxY) {
        StringBuilder sb = new StringBuilder();

        for (int y = 0; y < maxY; y++) {
            for (int x = 0; x < maxX; x++) {

                String cell = ".";

                if (LineOne.leftPoint.x() == x && LineOne.leftPoint.y() == y) {
                    cell = "L1";
                } else if (LineOne.rightPoint.x() == x && LineOne.rightPoint.y() == y) {
                    cell = "R1";
                } else if (LineTwo.leftPoint.x() == x && LineTwo.leftPoint.y() == y) {
                    cell = "L2";
                } else if (LineTwo.rightPoint.x() == x && LineTwo.rightPoint.y() == y) {
                    cell = "R2";
                }

                sb.append(String.format("%-3s", cell));
            }
            sb.append('\n');
        }

        sb.append("\n");
        sb.append("SquareSize=").append(squareSize).append('\n');
        sb.append("Line1: ").append(LineOne.leftPoint)
                .append(" -> ").append(LineOne.rightPoint).append('\n');
        sb.append("Line2: ").append(LineTwo.leftPoint)
                .append(" -> ").append(LineTwo.rightPoint).append('\n');

        return sb.toString();
    }

    public boolean isSquare() {

        var points = List.of(
                LineOne.leftPoint,
                LineOne.rightPoint,
                LineTwo.leftPoint,
                LineTwo.rightPoint
        );

        // Need exactly 4 corners
        if (new HashSet<>(points).size() != 4) {
            return false;
        }

        ArrayList<Integer> distances = new ArrayList<>(6);

        for (int i = 0; i < points.size(); i++) {
            for (int j = i + 1; j < points.size(); j++) {
                distances.add(distanceSquared(points.get(i), points.get(j)));
            }
        }

        Collections.sort(distances);

        int side = distances.get(0);

        if (side == 0) {
            return false;
        }

        // 4 equal sides
        if (distances.get(1) != side ||
                distances.get(2) != side ||
                distances.get(3) != side) {
            return false;
        }

        // 2 equal diagonals
        if (!distances.get(4).equals(distances.get(5))) {
            return false;
        }

        // Square (not rhombus):
        // diagonal² = 2 * side²
        return distances.get(4) == 2 * side;
    }

    private int distanceSquared(TreePoint a, TreePoint b) {
        int dx = a.x() - b.x();
        int dy = a.y() - b.y();

        return dx * dx + dy * dy;
    }
}
