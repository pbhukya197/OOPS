package com.polymorphism1;

public class Fan implements Remote{
	
	@Override
	public void on() {
		System.out.println("Fan is On...");
	}
	
	@Override
	public void off() {
		System.out.println("Fan is Off");
	}

}
