package com.inheritance;

public class Bike extends Vehicle{
	
	public Bike(String brand, int speed) {
		super(brand, speed);
	}
	
	@Override
	public void start() {
        System.out.println("Bike " + brand + " is starting at speed " + speed);
    }

    @Override
    public void stop() {
        System.out.println("Bike " + brand + " has stopped");
    }

}
