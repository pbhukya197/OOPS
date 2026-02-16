package com.polymorphism1;

public class AC implements Remote{

	@Override
	public void on() {
		System.out.println("AC is On...");
	}
	
	@Override
	public void off() {
		System.out.println("AC is Off...");
	}
	
}
