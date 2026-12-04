package gf.aoc.twentysix.day3;

import gf.aoc.twentysix.Day;

import java.util.*;

public class Day3_part2b implements Day {
    @Override
    public String processPart2(String input) {
        var lines = input.split("\\n");
        var points = new ArrayList<SquarePoint>();

        var maxY = lines.length;
        var maxX = lines[0].length();

        int[][] grid = new int[maxY][maxX];

        Map<Double, List<SquareLine>> linesByLength = new HashMap<>();
        for (int y = 0; y < lines.length; y++) {
            char[] chars = lines[y].toCharArray();

            for (int x = 0; x < chars.length; x++) {
                char character = chars[x];

                grid[y][x] = character == '#' ? 1 : 0;

                if (character != '#') {
                    continue;
                }

                var newPoint = new SquarePoint(x, y);

                for (var point : points) {
                    var line = new SquareLine(point, newPoint);
                    linesByLength
                            .computeIfAbsent(line.getLengthSquared(),
                                    k -> new ArrayList<>())
                            .add(line);
                }

                points.add(newPoint);
            }
        }

        var checked = new ArrayList<SquareLine>();
        Set<Square> squares = new HashSet<>();
        for(var sameLengthLines : linesByLength.values()) {
            for (int i = 0; i < sameLengthLines.size(); i++) {
                for (int j = i + 1; j < sameLengthLines.size(); j++) {
                    SquareLine line1 = sameLengthLines.get(i);
                    SquareLine line2 = sameLengthLines.get(j);

                    if (line1.buildsSquareWith(line2)) {

                        var square = new Square(line1, line2);

                        if (square.isSquare()) {
                            squares.add(square);
                        }
                    }
                }
            }
        }

        return (long) squares.size() + "";
    }


    @Override
    public String processPart1(String input) {
        return "";
    }

    public static void printGrid(int[][] grid) {
        for (int y = 0; y < grid.length; y++) {
            for (int x = 0; x < grid[y].length; x++) {
                System.out.print(grid[y][x] == 1 ? "# " : ". ");
            }
            System.out.println();
        }
    }

    record SquarePoint(int x, int y){
        public String toGridString(int maxX, int maxY) {
            StringBuilder sb = new StringBuilder();

            for (int y = 0; y < maxY; y++) {
                for (int x = 0; x < maxX; x++) {
                    sb.append(this.x == x && this.y == y ? "# " : ". ");
                }
                sb.append('\n');
            }

            return sb.toString();
        }

        @Override
        public String toString() {
            return "(" + x + "," + y + ")";
        }

        public double distanceSquared(SquarePoint other) {
            int dx = x - other.x;
            int dy = y - other.y;

            return dx * dx + dy * dy;
        }
    }

    record SquareLine(SquarePoint point1, SquarePoint point2){
        public String toGridString(int maxX, int maxY) {
            StringBuilder sb = new StringBuilder();

            for (int y = 0; y < maxY; y++) {
                for (int x = 0; x < maxX; x++) {

                    if ((point1.x() == x && point1.y() == y)
                            || (point2.x() == x && point2.y() == y)) {
                        sb.append("# ");
                    } else {
                        sb.append(". ");
                    }
                }
                sb.append('\n');
            }

            return sb.toString();
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }

            if (!(obj instanceof SquareLine(SquarePoint point3, SquarePoint point4))) {
                return false;
            }

            // order-independent
            return (point1.equals(point3) && point2.equals(point4))
                    || (point1.equals(point4) && point2.equals(point3));
        }

        @Override
        public int hashCode() {
            return point1.hashCode() + point2.hashCode();
        }

        @Override
        public String toString() {
            return point1 + " -> " + point2;
        }

        public double getLengthSquared(){
            int dx = point1.x - point2.x;
            int dy = point1.y - point2.y;

            return dx * dx + dy * dy;
        }

        public boolean isParrallelTo(SquareLine other){
            int dx1 = point2.x() - point1.x();
            int dy1 = point2.y() - point1.y();

            int dx2 = other.point2.x() - other.point1.x();
            int dy2 = other.point2.y() - other.point1.y();

            return dx1 * dy2 == dy1 * dx2;
        }

        public boolean pointsDontOverlapTo(SquareLine squareLine) {
            var points  = List.of(point1, point2, squareLine.point1, squareLine.point2);
            return points.stream().distinct().count() == points.size();
        }

        public boolean buildsSquareWith(SquareLine other) {
            if (!isParrallelTo(other)) {
                return false;
            }

            if (!pointsDontOverlapTo(other)) {
                return false;
            }

            if (Double.compare(getLengthSquared(), other.getLengthSquared()) != 0) {
                return false;
            }

            return Double.compare(
                    point1.distanceSquared(other.point1),
                    getLengthSquared()) == 0
                    &&
                    Double.compare(
                            point2.distanceSquared(other.point2),
                            getLengthSquared()) == 0;        }
    }

    record Square(SquareLine line1, SquareLine line2){
        private Set<SquarePoint> getPoints() {
            return Set.of(
                    line1.point1(),
                    line1.point2(),
                    line2.point1(),
                    line2.point2()
            );
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }

            if (!(obj instanceof Square other)) {
                return false;
            }

            return this.getPoints().equals(other.getPoints());
        }

        @Override
        public int hashCode() {
            // order-independent
            return line1.hashCode() + line2.hashCode();
        }

        public String toGridString(int maxX, int maxY) {
            StringBuilder sb = new StringBuilder();

            for (int y = 0; y < maxY; y++) {
                for (int x = 0; x < maxX; x++) {

                    String cell = ".";

                    if (line1.point1().x() == x && line1.point1().y() == y) {
                        cell = "A";
                    } else if (line1.point2().x() == x && line1.point2().y() == y) {
                        cell = "B";
                    } else if (line2.point1().x() == x && line2.point1().y() == y) {
                        cell = "C";
                    } else if (line2.point2().x() == x && line2.point2().y() == y) {
                        cell = "D";
                    }

                    sb.append(String.format("%-2s", cell));
                }

                sb.append('\n');
            }

            sb.append('\n');
            sb.append("A=").append(line1.point1()).append('\n');
            sb.append("B=").append(line1.point2()).append('\n');
            sb.append("C=").append(line2.point1()).append('\n');
            sb.append("D=").append(line2.point2()).append('\n');

            return sb.toString();
        }

        public boolean isSquare() {

            var points = List.of(
                    line1.point1(),
                    line1.point2(),
                    line2.point1(),
                    line2.point2()
            );

            // must have 4 distinct corners
            if (new HashSet<>(points).size() != 4) {
                return false;
            }

            ArrayList<Integer> distances = new ArrayList<>();

            for (int i = 0; i < points.size(); i++) {
                for (int j = i + 1; j < points.size(); j++) {
                    distances.add(distanceSquared(
                            points.get(i),
                            points.get(j)
                    ));
                }
            }

            Collections.sort(distances);

            int side = distances.get(0);

            // side length cannot be zero
            if (side == 0) {
                return false;
            }

            return
                    distances.get(0) == side &&
                            distances.get(1) == side &&
                            distances.get(2) == side &&
                            distances.get(3) == side &&
                            distances.get(4) == 2 * side &&
                            distances.get(5) == 2 * side;
        }

        private static int distanceSquared(SquarePoint a, SquarePoint b) {
            int dx = a.x() - b.x();
            int dy = a.y() - b.y();

            return dx * dx + dy * dy;
        }
    }
}
