package gf.aoc.twentysix.Day7;

import gf.aoc.twentysix.Day;

import java.awt.*;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.TreeMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

public class Day7 implements Day {

    Instruction shovel;
    @Override
    public String processPart1(String input) {
        var lines = input.split("\\n");
        var instructions = new ArrayList<Instruction>();
        for(var line : lines){
            var newInstruction = new Instruction(line);
            if(newInstruction.getIdentifier().equals("SHOVEL")){
                this.shovel = newInstruction;
            }
            instructions.add(newInstruction);
        }

        do{
           var unkownLocations = instructions.stream().filter(i -> !i.locationIsKnown()).toList();
            for(var instruction : unkownLocations){
                var identifiers = instruction.identifierNeededToSolve();
                var instructionsNeededToSolves = instructions.stream().filter(i -> identifiers.contains(i.getIdentifier()) && i.locationIsKnown()).toList();

                if(instructionsNeededToSolves.size() == identifiers.size()){
                    instruction.solveLocation(instructionsNeededToSolves);
                }
            }
        }while(!this.shovel.locationIsKnown());

        return shovel.getCoordinates();
    }

    // Currently solved agentically due to missing competence.
    @Override
    public String processPart2(String input) {
        var lines = input.split("\\n");
        var instructions = new HashMap<String, PointWithRelation>();
        for(var line : lines){
            parse(line, instructions);
        }
        if (!instructions.containsKey("X")) {
            throw new IllegalStateException("No point X in input");
        }

        // Every instruction is a linear equation; solve all points together
        // (propagation alone gets stuck on cyclic dependencies).
        var relations = new HashSet<Relationship>();
        for (var point : instructions.values()) {
            relations.addAll(point.getRelationships());
        }

        var x = solveComponent(instructions, relations, true);
        var y = solveComponent(instructions, relations, false);
        return x + "," + y;
    }

    private BigInteger solveComponent(HashMap<String, PointWithRelation> points, Set<Relationship> relations, boolean useX) {
        var pivots = new HashMap<String, Equation>();

        for (var point : points.values()) {
            if (point.isKnown()) {
                var eq = new Equation(BigInteger.valueOf(useX ? point.getX() : point.getY()));
                eq.coefficients.put(point.getIdentifier(), BigInteger.ONE);
                addEquation(pivots, eq);
            }
        }

        for (var rel : relations) {
            Equation eq;
            if (rel.getType() == InstructionType.from) {
                // A - B = offset
                eq = new Equation(BigInteger.valueOf(useX ? rel.getXOffset() : rel.getYOffset()));
                eq.add(rel.getPointA().getIdentifier(), 1);
                eq.add(rel.getPointB().getIdentifier(), -1);
            } else {
                // 2*B - A - C = 0
                eq = new Equation(BigInteger.ZERO);
                eq.add(rel.getPointB().getIdentifier(), 2);
                eq.add(rel.getPointA().getIdentifier(), -1);
                eq.add(rel.getPointC().getIdentifier(), -1);
            }
            addEquation(pivots, eq);
        }

        var target = pivots.get("X");
        if (target == null) {
            throw new IllegalStateException("X is not determined by the input");
        }

        var row = target.copy();
        while (true) {
            var other = row.coefficients.keySet().stream().filter(k -> !k.equals("X")).findFirst();
            if (other.isEmpty()) {
                break;
            }
            var pivot = pivots.get(other.get());
            if (pivot == null) {
                throw new IllegalStateException("X depends on free variable " + other.get());
            }
            row.eliminate(other.get(), pivot);
        }

        var coefficient = row.coefficients.get("X");
        var quotient = row.rhs.divideAndRemainder(coefficient);
        if (quotient[1].signum() != 0) {
            throw new IllegalStateException("X is not an integer coordinate");
        }
        return quotient[0];
    }

    private void addEquation(HashMap<String, Equation> pivots, Equation eq) {
        while (!eq.coefficients.isEmpty()) {
            var variable = eq.coefficients.firstKey();
            var pivot = pivots.get(variable);
            if (pivot == null) {
                pivots.put(variable, eq);
                return;
            }
            eq.eliminate(variable, pivot);
        }
        if (eq.rhs.signum() != 0) {
            throw new IllegalStateException("Input is contradictory");
        }
    }

    private static class Equation {
        final TreeMap<String, BigInteger> coefficients = new TreeMap<>();
        BigInteger rhs;

        Equation(BigInteger rhs) {
            this.rhs = rhs;
        }

        void add(String variable, int coefficient) {
            coefficients.merge(variable, BigInteger.valueOf(coefficient), BigInteger::add);
            if (coefficients.get(variable).signum() == 0) {
                coefficients.remove(variable);
            }
        }

        Equation copy() {
            var eq = new Equation(rhs);
            eq.coefficients.putAll(coefficients);
            return eq;
        }

        // this = this * pivot[variable] - pivot * this[variable], keeps everything integral
        void eliminate(String variable, Equation pivot) {
            var mine = coefficients.get(variable);
            var theirs = pivot.coefficients.get(variable);
            var result = new TreeMap<String, BigInteger>();
            for (var e : coefficients.entrySet()) {
                result.merge(e.getKey(), e.getValue().multiply(theirs), BigInteger::add);
            }
            for (var e : pivot.coefficients.entrySet()) {
                result.merge(e.getKey(), e.getValue().multiply(mine).negate(), BigInteger::add);
            }
            result.values().removeIf(v -> v.signum() == 0);
            rhs = rhs.multiply(theirs).subtract(pivot.rhs.multiply(mine));

            var gcd = rhs.abs();
            for (var v : result.values()) {
                gcd = gcd.gcd(v);
            }
            coefficients.clear();
            coefficients.putAll(result);
            if (gcd.signum() != 0 && !gcd.equals(BigInteger.ONE)) {
                final var divisor = gcd;
                coefficients.replaceAll((k, v) -> v.divide(divisor));
                rhs = rhs.divide(divisor);
            }
        }
    }

    private void parse(String instruction, HashMap<String, PointWithRelation> instructions){
        var identifier = instruction.split("is")[0].trim();
        InstructionType type;

        if(instruction.contains("at")){
            var numbers = instruction.split("at")[1].split(",");
            var x = Integer.parseInt(numbers[0].trim());
            var y = Integer.parseInt(numbers[1].trim());
            var pointA = getOrCreatePoint(instructions, identifier);
            pointA.x = x;
            pointA.y = y;
        }else if(instruction.contains("from")){
            type = InstructionType.from;
            var importantParts = instruction.split("is")[1].split("from");
            var offsetFrom = importantParts[1].trim();
            var numbers = importantParts[0].split(",");
            var xOffset = Integer.parseInt(numbers[0].trim());
            var yOffset = Integer.parseInt(numbers[1].trim());
            var pointA = getOrCreatePoint(instructions, identifier);
            var pointB = getOrCreatePoint(instructions, offsetFrom);
            var rel = new Relationship(type, xOffset, yOffset, pointA, pointB);
            pointA.relationships.add(rel);
            pointB.relationships.add(rel);

        }else if(instruction.contains("between")){
            type = InstructionType.between;
            var importantParts = instruction.split("between")[1].split("and");
            var betweenFirst = importantParts[0].trim();
            var betweenSecond = importantParts[1].trim();
            var pointA = getOrCreatePoint(instructions, betweenFirst);
            var pointC = getOrCreatePoint(instructions, betweenSecond);
            var pointB = getOrCreatePoint(instructions, identifier);
            var rel = new Relationship(type, pointA, pointB, pointC);
            pointA.relationships.add(rel);
            pointB.relationships.add(rel);
            pointC.relationships.add(rel);
        }
    }

    private static PointWithRelation getOrCreatePoint(HashMap<String, PointWithRelation> instructions, String pointName) {
        var point = instructions.get(pointName);
        if(point == null){
            point = new PointWithRelation(pointName);
            instructions.put(pointName, point);
        }

        return point;
    }
}