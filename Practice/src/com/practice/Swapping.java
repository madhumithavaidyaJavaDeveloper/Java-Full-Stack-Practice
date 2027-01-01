package com.practice;
import java.util.Scanner;

public class Swapping {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value of x: ");
		int x = sc.nextInt();
		System.out.println("Enter the value of y: ");
		int y = sc.nextInt();
		sc.close();
		
		int temp = x;
		x = y;
		y = temp;
		 
		System.out.println("The value of x after swapping: " +x);
		System.out.println("The value of y after swapping: " +y);
		
	}

}
