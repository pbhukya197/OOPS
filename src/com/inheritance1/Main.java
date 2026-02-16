package com.inheritance1;

public class Main {
	public static void main(String[] args) {
	
	Shape r = new Rectangle(10, 5);
    Shape c = new Circle(7);
    Shape t = new Triangle(8, 4);

    System.out.println("Rectangle Area: " + r.area());
    System.out.println("Circle Area: " + c.area());
    System.out.println("Triangle Area: " + t.area());
    
	}
}
