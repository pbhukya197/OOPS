package com.inheritance2;

public abstract class Employee {

    protected String name;
    protected double baseSalary;

    public Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    // must be implemented by subclasses
    public abstract double calculateSalary();
}