package com.encapsulation;

public class Car {

    private double fuel; // in liters

    // constructor
    public Car(double initialFuel) {
        if (initialFuel >= 0) {
            this.fuel = initialFuel;
        } else {
            this.fuel = 0;
        }
    }

    // add fuel
    public void refuel(double liters) {
        if (liters > 0) {
            fuel += liters;
            System.out.println("Refueled: " + liters + " liters");
        } else {
            System.out.println("Invalid fuel amount");
        }
    }

    // drive car
    public void drive(double km) {
        double fuelNeeded = km / 10; // 10 km per liter

        if (km <= 0) {
            System.out.println("Distance must be positive");
        } else if (fuelNeeded <= fuel) {
            fuel -= fuelNeeded;
            System.out.println("Car driven " + km + " km");
        } else {
            System.out.println("Not enough fuel to drive");
        }
    }

    // fuel getter
    public double getFuel() {
        return fuel;
    }

    public static void main(String[] args) {

        Car car = new Car(5); // 5 liters

        car.drive(20);  // uses 2 liters
        car.refuel(3);
        car.drive(50);  // uses 5 liters

        System.out.println("Remaining Fuel: " + car.getFuel() + " liters");
    }
}
