package com.polymorphism1;

public class Main {
	
	public static void main(String[] args) {
	
	Remote remote;
	
	remote = new TV();
	remote.on();
	remote .off();
	
	remote = new AC();
	remote.on();
	remote.off();
	
	remote = new Fan();
	remote.on();
	remote.off();
	
	}
}
