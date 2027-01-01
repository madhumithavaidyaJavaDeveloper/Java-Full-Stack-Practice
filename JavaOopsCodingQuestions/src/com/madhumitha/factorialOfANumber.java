package com.madhumitha;

import java.util.Scanner;

public class factorialOfANumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number to get factorial value: ");
		int x = sc.nextInt();
		sc.close();
		int result=1;
		for(int i=x;i>1;i--)
		{
			result=result*i;
		}
		System.out.println("factorial of given number " +x+ " is " +result);

	}

}
