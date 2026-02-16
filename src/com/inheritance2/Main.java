package com.inheritance2;

public class Main {
    public static void main(String[] args) {

        Employee e1 = new Manager("Alice", 50000, 10000);
        Employee e2 = new Developer("Bob", 40000, 20, 500);

        System.out.println("Manager Salary: " + e1.calculateSalary());
        System.out.println("Developer Salary: " + e2.calculateSalary());
    }
}