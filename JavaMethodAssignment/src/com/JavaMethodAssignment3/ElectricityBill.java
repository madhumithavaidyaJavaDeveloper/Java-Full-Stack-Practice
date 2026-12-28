package com.JavaMethodAssignment3;

public class ElectricityBill {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}
	class electricityBill{
		public int calculateUnitsConsumed(int previousReading, int currentReading) {
		int unitsConsumed = previousReading - currentReading;
		return unitsConsumed;
		}
	}

}
