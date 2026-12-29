package com.assignment;

public class SmallestNum {

	public static void main(String[] args) {
		float num1 = 50.5f, num2 = 50.6f, num3 = 50.4f;
		
		
		System.out.println((num1<num2) ? ((num1<num3) ? ("num1 is smallest") : ("num3 is smallest")) : ((num2<num3) ? ("num2 is smallest") : ("num3 is smallest")));

	}

}
