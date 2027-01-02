package com.ElectricBillCalculation;
import java.util.Scanner;

public class Electricity {

	public static void main(String[] args) {
	CalculateElectricBill ceb = new CalculateElectricBill();	
	Scanner sc =new Scanner(System.in);
	System.out.println("Enter the consumed units: ");
	int consumedUnits = sc.nextInt();
	sc.close();
	int bill = ceb.getBill(consumedUnits);
	System.out.println("TotalBill is: " +bill);
	

	}
}
	class CalculateElectricBill{
		public int getBill(int units1) {
			int totalBill = 0;
			if(units1 <= 100) {
				totalBill = units1 * 2;
			}else if(units1 <= 150) {
				totalBill =(100 * 2) + (units1 - 100) * 5;
			}else if(units1 <= 200) {
				totalBill =(100 * 2) + (50 * 5) + (units1 - 150) * 10;
			}else if(units1 <= 300) {
				totalBill =(100 * 2) + (50 * 5) + (50 * 10) + (units1 - 200) * 15;
			}else {
				totalBill =(100 * 2) + (50 * 5) + (50 * 10) + (100 * 25) + (units1 - 300) * 20;
			}
			return totalBill;
			
	}
}


