package com.polymorphism2;

public abstract class Notification {
	
	protected String message;
	
	public Notification(String message) {
		this.message = message;
	}
	
	public abstract void sendMessage();

}
