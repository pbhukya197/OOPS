package com.polymorphism2;

public class Email extends Notification{

	public Email(String message) {
        super(message);
    }

    @Override
    public void sendMessage() {
        System.out.println("Sending Email: " + message);
    }
	
}
