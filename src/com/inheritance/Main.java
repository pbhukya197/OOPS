package com.inheritance;

public class Main {

	public static void main(String[] args) {

        Vehicle car = new Car("Toyota", 120);
        Vehicle bike = new Bike("Yamaha", 90);

        car.start();
        car.stop();

        bike.start();
        bike.stop();
    }
}
