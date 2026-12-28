package com.practice;

public class PrimeNum {

	public static void main(String[] args) {
		int num=3;
		boolean isPrime=true;
		
		for(int i=2; i<num; i++)
		{
			if(num % i == 0)
			{
				isPrime=false;
				break;
			}
		}
		if(isPrime)
		{
			System.out.println(num+" is Prime Number");
		}else {
			System.out.println(num+" is Not a Prime Number");
		}

	}

}
