package com.assignment4;
import java.util.Scanner;
public class MedicinePrescription {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Medicine Recommendation");
		System.out.println("--------------------------");
		System.out.println("Enter your disease:");
		String disease = sc.nextLine();
		sc.close();
		
		if(disease.equals("fever")) {
			System.out.println("Recommended Medicine:Dolo 650,Calpol");
		}else if(disease.equals("headache")) {
			System.out.println("Recommended Medicine:Saridon,Nimdis");
		}else if(disease.equals("cold")) {
			System.out.println("Recommended Medicine:Citirizine,Cheston cold");
		}else if(disease.equals("vomiting")) {
			System.out.println("Recommended Medicine:Ondem,Domstal");
		}else if(disease.equals("acidity")) {
			System.out.println("Recommended Medicine:Pan-D,Digene");
		}else if(disease.equals("allergy")) {
			System.out.println("Recommended Medicine:Allegra,Levocetirizen");
		}else if(disease.equals("toothache")) {
			System.out.println("Recommended Medicine:Ketorol-DT,Zerodol-SP");
		}else if(disease.equals("ulcer")) {
			System.out.println("Recommended Medicine:Becosules,Folitrax");
		}else if(disease.equals("diabetes")) {
			System.out.println("Recommended Medicine:Glycomet,Janumet");
		}else if(disease.equals("blood pressure")) {
			System.out.println("Recommended Medicine:Telma,Amlokind");
		}else {
			System.out.println("No matching madicine found.\n Consult a doctor for proper medication");
		}

	}

}
