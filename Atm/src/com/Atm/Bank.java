package com.Atm;
import java.util.Scanner;

public class Bank {

	public static void main(String[] args) {
		ATM atm1 = new ATM();
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Select your Option\n1.Check Balance\n2.Withdraw\n3.Deposit\n4.Change PIN");
		int userInput = sc.nextInt();
		
		atm1.AtmLogic(userInput);

	}

}

class ATM{
	public int balance = 1000;
	public int originalPIN = 1234;
	public void AtmLogic(int option) {
		Scanner sc1 = new Scanner(System.in);
		
		switch(option) {
		case 1:
			System.out.println("Check balance option you are selected.");
			System.err.println("Enter your PIN");
			int userPIN = sc1.nextInt();
			if(userPIN == originalPIN) {
				System.out.println("Your current Balance is " + balance);
			}else {
				System.err.println("Incorrect PIN. PLease Try again....");
			}
	
			break;
			
		case 2:
			System.out.println("Withdraw option you are selected.");
			
			System.err.println("Enter your PIN");			
			int userPIN1 = sc1.nextInt();

			System.out.println("ENter amount to withdraw.");
			int amount = sc1.nextInt();

			if(userPIN1 == originalPIN) {
				if(amount + 500 <=1000) {
					balance = balance - amount;
					System.out.println("AFter withdraw your current balance is " + balance);
				}else {
					System.err.println("Insufficient Balance.");
				}
			}else {
				System.err.println("Incorrect PIN. PLease Try again....");
			}
			
			break;
			
		case 3:
			
			System.out.println("Deposit option you are selected.");
			System.err.println("Enter your PIN");			
			int userPIN2 = sc1.nextInt();

			System.out.println("ENter amount to withdraw.");
			int amount1 = sc1.nextInt();
			if(userPIN2 == originalPIN) {
				if(amount1>0) {
					balance = balance + amount1;
					System.out.println("AFter Deposit your current balance is " + balance);
				}else {
					System.err.println("Invalid Amount, amount should be more than 0");
				}
			}else {
				System.err.println("Incorrect PIN. PLease Try again....");
			}
			
			
			break;
			
		case 4:
			System.out.println("Change PIN option you are selected.");
			System.err.println("Enter your PIN");			
			int userPIN3 = sc1.nextInt();
			
			if(userPIN3 == originalPIN) {
			
			System.out.println("Enter new PIN");
			int newPIN = sc1.nextInt();
			
			System.out.println("Confirm new PIN");
			int confirmPIN = sc1.nextInt();
			
			if(newPIN == confirmPIN ) {
				
				if(newPIN >=1000 && newPIN <= 9999) {
					newPIN = originalPIN;
					System.out.println("PIN changed successfully");
					}else {
						System.out.println("newPIN and confirmPIN do not match, it must be same");
					}
			
			}else
				{
					System.out.println("Incorrect PIN. Please try again");
				}
			}
			
			break;
		
		default:
			System.out.println("Invalid option. pls select 1-4");
			break;
		}
	}
}
	
	
	




	
