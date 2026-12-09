package gf.aoc.twentysix;

import lombok.Getter;
import lombok.Setter;

import java.awt.*;
import java.util.*;
import java.util.List;
import java.util.stream.Stream;

public class Day6 implements Day {

    Light light1;
    Light light2;
    Light light3;

    @Override
    public String processPart1(String input) {
        var lines = input.split("\\n");
        var dict = new HashMap<String, Light>();

        for(var line : lines) {
            var split = line.split("-");
            var id = split[0];
            var neighbours = split[1].split(",");
            Light light;
            if(dict.containsKey(id)){
                light = dict.get(id);
            }else {
                light = new Light(id);
                dict.put(id, light);
            }
            for(var neighbour : neighbours){
                var neighbourLight = dict.get(neighbour);
                if(neighbourLight != null){
                    light.isConnectedTo(neighbourLight);
                    neighbourLight.isConnectedTo(light);
                }else{
                    var newLight = new Light(neighbour);
                    dict.put(neighbour, newLight);
                    light.isConnectedTo(newLight);
                    newLight.isConnectedTo(light);
                }
            }
        }

        var lights = dict.values().stream().toList();

        var grid = buildGrid(lights);

        printGrid(grid);

        return getCenter(grid).id + "";
    }

    @Override
    public String processPart2(String input) {
        var lines = input.split("\\n");
        var dict = new HashMap<String, Light>();

        for(var line : lines) {
            var split = line.split("-");
            var id = split[0];
            var neighbours = split[1].split(",");
            Light light;
            if(dict.containsKey(id)){
                light = dict.get(id);
            }else {
                light = new Light(id);
                dict.put(id, light);
            }
            for(var neighbour : neighbours){
                var neighbourLight = dict.get(neighbour);
                if(neighbourLight != null){
                    light.isConnectedTo(neighbourLight);
                    neighbourLight.isConnectedTo(light);
                }else{
                    var newLight = new Light(neighbour);
                    dict.put(neighbour, newLight);
                    light.isConnectedTo(newLight);
                    newLight.isConnectedTo(light);
                }
            }
        }

        var lights = dict.values().stream().toList();

        var grid = buildGrid(lights);

        rearangeGrid(grid);

        return "";
    }


    private Light getCenter(List<List<Light>> grid){
        var center = grid.size() / 2;
        var centerRow = grid.get(center);
        return centerRow.get(centerRow.size()/2);
    }

    public static void printGrid(List<List<Light>> grid) {
        for (List<Light> row : grid) {
            for (Light light : row) {
                System.out.printf("%6d", light.getId());
            }
            System.out.println();
        }
    }


    private List<List<Light>> buildGrid(List<Light> lights){
        var corner = lights.stream()
                .filter(Light::isCorner)
                .toList().getFirst();

        var firstRow = getFirstRow(corner);
        List<List<Light>> grid = new ArrayList<>();
        grid.add(firstRow);
        Set<Light> visited = new HashSet<>(firstRow);

        List<Light> currentRow = firstRow;
        var rowIndex = 0;
        while (true) {
            List<Light> nextRow = new ArrayList<>();

            for (var index = 0; index < currentRow.size(); index++) {
                var light = currentRow.get(index);
                if(index > 0){
                    light.left = currentRow.get(index-1);
                }

                if((index+1) < currentRow.size()){
                    light.right = currentRow.get(index+1);
                }

                if(rowIndex > 0){
                    light.top = grid.get(rowIndex-1).get(index);
                }

                Light below = light.getConnectedTo().stream()
                        .filter(n -> !visited.contains(n))
                        .findFirst()
                        .orElse(null);

                light.bottom = below;
                light.indexInListColumn = index;
                light.indexInListRow = rowIndex;
                if(light.id == 1){
                    light.x = 47;
                    light.y = 30;
                    light1 = light;
                }else if(light.id == 2){
                    light.x = 29;
                    light.y = 59;
                    light2 = light;
                }else if(light.id == 3){
                    light.x = 56;
                    light.y = 35;
                    light3 = light;
                }

                if(below == null){
                    return grid;
                }

                nextRow.add(below);
            }
            rowIndex++;
            grid.add(nextRow);
            visited.addAll(nextRow);
            currentRow = nextRow;
        }

    }

    List<Light> getFirstRow(Light corner){
        if(corner.getNumberOfNeighbours() != 2){
            throw new IllegalArgumentException("Not corner");
        }

        List<Light> firstRow = new ArrayList<>();

        var current = corner;
        var next = corner;
        var previousElement = corner;

        firstRow.add(corner);

        do {
            Light finalPreviousElement = previousElement;
            next = current.connectedTo.stream().filter(light -> (light.isEdge() || light.isCorner()) && !Objects.equals(light, finalPreviousElement)).findFirst().orElse(null);
            previousElement = current;
            current = next;
            firstRow.add(current);
        }while(next != null && !next.isCorner());

        return firstRow;
    }

    private void rearangeGrid(List<List<Light>> grid){

    }
}

@Getter
@Setter
class Light {
    List<Light> connectedTo = new ArrayList<>();
    Integer id;
    Integer x;
    Integer y;
    Integer indexInListRow;
    Integer indexInListColumn;
    Light top;
    Light bottom;
    Light left;
    Light right;

    public Light(String id){
        this.id = Integer.parseInt(id);
    }
    Integer getNumberOfNeighbours(){
        return this.connectedTo.size();
    }

    boolean isEdge(){
        return this.getNumberOfNeighbours() == 3;
    }

    boolean isCorner(){
        return this.getNumberOfNeighbours() == 2;
    }

    public void isConnectedTo(Light neighbourLight) {
        if(!this.connectedTo.contains(neighbourLight)){
            this.connectedTo.add(neighbourLight);
        }
    }
}