package com.polymorphism1;

public class TV implements Remote{

	@Override
	public void on() {
		System.out.println("TV is On...");
	}
	
	@Override
	public void off() {
		System.out.println("TV is Off...");
	}
	
}
