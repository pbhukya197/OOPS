package com.inheritance;

public class Vehicle {
	protected String brand;
	protected int speed;
	
	public Vehicle(String brand, int speed) {
		this.brand = brand;
		this.speed = speed;
	}
	
	public void start() {
		System.out.println("Vehicle is starting...");
	}
	
	public void stop() {
		System.out.println("Vehicle is stopping...");
	}
}
