package com.practice;

import java.util.Scanner;

public class Swapped {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value of x: ");
		int x = sc.nextInt();
		System.out.println("Enter the value of y: ");
		int y = sc.nextInt();
		sc.close();
		
		x = x + y;
		y = x - y;
		x = x - y;
		
		 
		System.out.println("The value of x after swapping: " +x);
		System.out.println("The value of y after swapping: " +y);
		

	}

}
