package com.madhumitha;

public class factorialOfANumber {

	public static void main(String[] args) {
		int x=4;
		int result=1;
		for(int i=x;i>1;i--)
		{
			result=result*i;
		}
		System.out.println("factorial of given number " +x+ " is " +result);

	}

}
