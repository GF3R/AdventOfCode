package gf.aoc.twentysix.Day7;

import gf.aoc.Coordinate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Relationship {
    InstructionType type;
    PointWithRelation pointA;
    PointWithRelation pointB;
    PointWithRelation pointC;
    private Integer xOffset;
    private Integer yOffset;

    @Override
    public String toString() {
        if(type == InstructionType.between){
            return pointA +"-->"+pointB+"<--"+pointC;
        }else if(type == InstructionType.from){
            return pointA +"x:"+this.xOffset+",y:"+this.yOffset+pointB;
        }

        return pointA.toString();
    }

    public Relationship(InstructionType type, int xOffset, int yOffset, PointWithRelation pointA, PointWithRelation pointB) {
        this.type = type;
        this.xOffset = xOffset;
        this.yOffset = yOffset;
        this.pointA = pointA;
        this.pointB = pointB;
    }

    public Relationship(InstructionType type, PointWithRelation pointA, PointWithRelation pointB, PointWithRelation pointC) {
        this.type = type;
        this.pointA = pointA;
        this.pointB = pointB;
        this.pointC = pointC;
    }

    public Coordinate calculateCoordinatesFor(PointWithRelation target) {

        if (type == InstructionType.from) {

            if (target == pointA && pointB.isKnown()) {
                return new Coordinate(
                        pointB.getX() + xOffset,
                        pointB.getY() + yOffset
                );
            }

            if (target == pointB && pointA.isKnown()) {
                return new Coordinate(
                        pointA.getX() - xOffset,
                        pointA.getY() - yOffset
                );
            }

        } else if (type == InstructionType.between) {

            // solve A from B and C
            if (target == pointA && pointB.isKnown() && pointC.isKnown()) {

                int dx = pointC.getX() - pointB.getX();
                int dy = pointC.getY() - pointB.getY();

                return new Coordinate(
                        pointB.getX() - dx,
                        pointB.getY() - dy
                );
            }

            // solve C from A and B
            if (target == pointC && pointA.isKnown() && pointB.isKnown()) {

                int dx = pointB.getX() - pointA.getX();
                int dy = pointB.getY() - pointA.getY();

                return new Coordinate(
                        pointB.getX() + dx,
                        pointB.getY() + dy
                );
            }

            // solve B from A and C
            if (target == pointB && pointA.isKnown() && pointC.isKnown()) {

                return new Coordinate(
                        (pointA.getX() + pointC.getX()) / 2,
                        (pointA.getY() + pointC.getY()) / 2
                );
            }
        }

        return null;
    }
}
