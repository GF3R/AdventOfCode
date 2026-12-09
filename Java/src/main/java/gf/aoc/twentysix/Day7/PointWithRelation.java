package gf.aoc.twentysix.Day7;

import lombok.Getter;
import lombok.Setter;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class PointWithRelation {
    String identifier;
    List<Relationship> relationships = new ArrayList<>();
    Integer x;
    Integer y;

    public PointWithRelation(String identifier) {
        this.identifier = identifier;
    }

    @Override
    public String toString() {
        return this.identifier + " x:" + this.x + ",y:" + this.y + " relations:" + relationships.size();
    }

    public boolean isKnown(){
        return this.x != null && this.y != null;
    }

    public String getCoordinates() {
        return this.x + "," + this.y;
    }

    public boolean solve() {

        if (isKnown()) {
            return false;
        }

        for (Relationship relationship : relationships) {

            var coordinates = relationship.calculateCoordinatesFor(this);

            if (coordinates != null) {
                this.x = coordinates.x();
                this.y = coordinates.y();
                return true;
            }
        }

        return false;
    }
}

