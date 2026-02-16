package com.polymorphism2;

public class Main {

	public static void main(String[] args) {

        Notification n1 = new Email("Welcome to our service!");
        Notification n2 = new SMS("Your OTP is 1234");
        Notification n3 = new WhatsApp("Hi! This is a WhatsApp alert");

        n1.sendMessage();
        n2.sendMessage();
        n3.sendMessage();
    }	
	
}
