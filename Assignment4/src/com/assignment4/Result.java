package com.assignment4;

import java.util.Scanner;
public class Result {
	public static void main(String[] args)
	{
		Scanner sc =new Scanner(System.in);
		System.out.println("Student Grade");
		System.out.println("--------------------------");
		System.out.print("enter the marks obtained in Physics:");
		int m1 = sc.nextInt();
		System.out.print("enter the marks obtained in Maths:");
		int m2 = sc.nextInt();
		System.out.print("enter the marks obtained in Social:");
		int m3 = sc.nextInt();
		System.out.print("enter the marks obtained in Kannada:");
		int m4 = sc.nextInt();
		System.out.print("enter the marks obtained in Hindi:");
		int m5 = sc.nextInt();
		System.out.print("enter the marks obtained in English:");
		int m6 = sc.nextInt();
		sc.close();
		Result res = new Result();
		res.checkGrade(m1, m2, m3, m4, m5, m6);
	}
	
	public void checkGrade(int m1, int m2, int m3, int m4, int m5, int m6) {
		int totalMarks = m1+m2+m3+m4+m5+m6;
		double percentage = (totalMarks / 600.0) * 100;
		
		System.out.println("Percentage=" +percentage + "%");
		
			if(percentage >= 85) {
			System.out.println("Grade: A+");
			}else if(percentage >=75){
			System.out.println("Grade: A");
			}else if(percentage >=50){
			System.out.println("Grade: B");
			}else if(percentage >=35){
			System.out.println("Grade: C");
			}else {
			System.out.println("Grade: Fail");
			}
		}
}
