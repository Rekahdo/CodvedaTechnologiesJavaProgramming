
package com.rekahdo.basic_calculator;

import java.util.*;

public class Operation {

    private static int idGen = 0;
    private int id;
    private final String name;
    private final String sign;
    private static ArrayList<Operation> instances = new ArrayList<>();

    public Operation(String name, String sign) {
        this.id = ++idGen;
        this.name = name;
        this.sign = sign;
        instances.add(this);
    }

    public Operation(String name) {
        this(name, null);
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSign() {
        return sign;
    }

    public static ArrayList<Operation> getInstances() {
        return instances;
    }

    public static Optional<Operation> findById(int id){
        return Operation.getInstances().stream().filter(op -> Objects.equals(op.id, id)).findFirst();
    }

    public static Integer retrieveFirstId(){
        return retrieveIds().stream().min(Comparator.comparingInt(value -> value)).orElse(0);
    }

    public static Integer retrieveLastId(){
        return retrieveIds().stream().max(Comparator.comparingInt(value -> value)).orElse(0);
    }

    public static List<Integer> retrieveIds(){
        return Operation.getInstances().stream().map(Operation::getId).toList();
    }

    @Override
    public String toString() {
        return String.format("Operation{id: %d, name: %s, sign: %s}", id, name, sign);
    }
}
