package com.polymorphism2;

public class WhatsApp extends Notification{

	public WhatsApp(String message) {
        super(message);
    }

    @Override
    public void sendMessage() {
        System.out.println("Sending WhatsApp message: " + message);
    }
	
}
