package com.JavaAssignment1;

public class Mobile {
	String brand;
	String model;
	String color;
	double price;
	
	public static void main(String[] args) {
		
		Mobile mb = new Mobile();
		
		System.out.println("Mobile Phone Details");
		System.out.println("--------------------");
		System.out.println("brand: " + mb.brand);
		System.out.println("model: " + mb.model);
		System.out.println("color: " + mb.color);
		System.out.println("price: " + mb.price);
	}
}
