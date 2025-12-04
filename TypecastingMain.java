package com.bpi.Activity2;
import java.util.Scanner;

public class TypecastingMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scanner = new Scanner(System.in);

        // 1) Read the user's age as a String
        System.out.print("Enter your age: ");
        String ageStr = scanner.nextLine();

        // 2) Convert the String into an int
        int ageInt = Integer.parseInt(ageStr.trim());

        // 3) Convert the int into a double
        double ageDouble = (double) ageInt;

        // 4) Display both the int and double versions
        System.out.println("Age (int): " + ageInt);
        System.out.println("Age (double): " + ageDouble);

        scanner.close();
    }
}