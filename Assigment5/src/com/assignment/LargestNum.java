package com.assignment;

public class LargestNum {

	public static void main(String[] args) {
		
		int num1 = 100, num2 = 50, num3 = 626;
		
		System.out.println((num1>num2) ? ((num1>num3) ? ("num1 is largest") : ("num3 is largest")) : ((num2>num3) ? ("num2 is largest") : ("num3 is largest")));

	}

}
