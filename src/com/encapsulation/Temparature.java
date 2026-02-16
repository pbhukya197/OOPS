package com.encapsulation;

public class Temparature {

	private double celsius;
	
	Temparature(double celsius){
		this.celsius = celsius;
	}

	public double toFahrenheit() {
		return (celsius * (9.0/5)) + 32;
	}
	
	public double toKelvin() {
		return celsius + 273.15;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Temparature temp = new Temparature(52.6);
		System.out.println("Fahrenheit: " + temp.toFahrenheit());
        System.out.println("Kelvin: " + temp.toKelvin());
		
	}

}
