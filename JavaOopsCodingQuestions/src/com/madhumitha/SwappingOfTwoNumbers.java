package com.madhumitha;

public class SwappingOfTwoNumbers {

	public static void main(String[] args) {
		int x=20;
		int y=50;
//		int temp=x;
//		 x=y;
//		 y=temp;
		
		x=x+y;
		y=x-y;
		x=x-y;
		System.out.println("x:" +x);
		System.out.println("y:" +y);
		
		

	}

}
