package com.madhumitha;
import java.util.Scanner;

public class FibonacciSeries {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enetr the first number: ");
		int fno = sc.nextInt();
		System.out.println("Enetr the second number: ");
		int sno = sc.nextInt();
		sc.close();
		int result=fno+sno;
		
		while(result<100)
		{
			System.out.println(result);
			fno=sno;
			sno=result;
			result=fno+sno;
		}
	}

}
