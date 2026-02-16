package com.polymorphism2;

public class SMS extends Notification{

	public SMS(String message) {
		super(message);
	}
	
	@Override
	public void sendMessage() {
		System.out.println("Sending SMS: " + message);
	}
	
}
