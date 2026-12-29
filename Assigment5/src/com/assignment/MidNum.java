package com.assignment;

public class MidNum {

	public static void main(String[] args) {
		int num1 = 200;
		int num2 = 300;
		float num3 = 295.6f;
		
		System.out.println(((num1>num2 && num1<num3) || (num1<num2 && num1>num3)) ? ("mid number is:" +num1) : ((num2>num1 && num2<num3) || (num2<num1 && num2>num3)) ? ("mid number is:" +num2) : ("mid number is:" +num3));
	}

}
