package com.week;
import java.util.Scanner;

public class WeekDays {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter a day name: ");
        String userDayName = sc.next();

        Day d1 = new Day();
        int dayNo1 = d1.getDayNumber(userDayName);
        System.out.println(dayNo1);
        sc.close();
    }
}

class Day {
    public int getDayNumber(String dayName) {
    	int result = 0;
        switch (dayName) {
            case "Monday":
                result = 1;
                break;
            case "Tuesday":
                result = 2;
                break;
            case "Wednesday":
                result = 2;
                break;
            case "Thursday":
                result = 2;
                break;
            case "Friday":
                result = 5;
                break;
            case "Saturday":
                result = 6;
                break;
            case "Sunday":
                result = 7;
                break;
            
        }
        return result;
	}

}
