package com.classobjectmethod;

public class RectangleCalculator {

	double length;
	double width;
	
	public RectangleCalculator(double length, double width) {
		this.length = length;
		this.width = width;
	}
	
	double area() {
		double areaOfRectangle = length * width;
		return areaOfRectangle;
	}
	
	double perimeter() {
		double perimeter = 2 * (length + width);
		return perimeter;
	}
	
	void display() {
		System.out.println("Area of Rectangle : "+area());
		System.out.println("Perimeter of Rectangle : "+perimeter());
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RectangleCalculator r = new RectangleCalculator(11.2, 5.4);
		RectangleCalculator a = new RectangleCalculator(23.7, 15.6);
		
		r.display();
		a.display();
	}

}
