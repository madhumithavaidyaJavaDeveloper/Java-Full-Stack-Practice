package com.JavaAssignment1;

public class Car {
	String carBrand;
	String carModel;
	String color;
	double price;

	public static void main(String[] args) {
	
	Car c = new Car();
	
	System.out.println("Car Details");
	System.out.println("--------------------");
	System.out.println("carBrand: " + c.carBrand);
	System.out.println("carModel: " + c.carModel);
	System.out.println("color: " + c.color);
	System.out.println("price: " + c.price);
	}
}
