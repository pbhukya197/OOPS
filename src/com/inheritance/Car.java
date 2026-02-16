package com.inheritance;

public class Car extends Vehicle {

    public Car(String brand, int speed) {
        super(brand, speed);
    }

    @Override
    public void start() {
        System.out.println("Car " + brand + " is starting at speed " + speed);
    }

    @Override
    public void stop() {
        System.out.println("Car " + brand + " has stopped");
    }
}
