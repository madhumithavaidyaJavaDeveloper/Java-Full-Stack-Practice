package com.Bill;
import java.util.Scanner;

public class Bill {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter total total: ");
		int total = sc.nextInt();
		
		switch(total) {
		case 1000:
		case 2000:
		case 2500:
			System.out.println("Your total: " +total);
			System.err.println("Congrats.....You unlocked 10% off");
			int discountedAmount = total * 10/100;
			int finalbill = total - discountedAmount;
			System.out.println("your final bill after 10% discount: " +finalbill);
			break;
		case 3000:
		case 7000:
			System.out.println("Your total: " +total);
			System.err.println("Congrats.....You unlocked 30% off");
			int discountedAmount1 = total * 30/100;
			int finalbill1 = total - discountedAmount1;
			System.out.println("your final bill after 30% discount: " +finalbill1);
			break;
		case 8000:
			System.out.println("Your total: " +total);
			System.err.println("Congrats.....You unlocked 35% off");
			int discountedAmount2 = total * 35/100;
			int finalbill2 = total - discountedAmount2;
			System.out.println("your final bill after 35% discount: " +finalbill2);
			break;
		case 10000:
		case 15000:
			System.out.println("Your total: " +total);
			System.err.println("Congrats.....You unlocked 40% off");
			int discountedAmount3 = total * 40/100;
			int finalbill3 = total - discountedAmount3;
			System.out.println("your final bill after 40% discount: " +finalbill3);
			break;
		case 20000:
			System.out.println("Your total: " +total);
			System.err.println("Congrats.....You unlocked 70% off");
			int discountedAmount4 = total * 70/100;
			int finalbill4 = total - discountedAmount4;
			System.out.println("your final bill after 70% discount: " +finalbill4);
			break;
			default:
				System.out.println("Sorry....no discount available");
		}
		
	}

}
