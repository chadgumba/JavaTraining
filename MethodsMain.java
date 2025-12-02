/**
 * 
 */
package com.bpi.A3Methods;
import java.util.Scanner;
/**
 * 
 */
public class MethodsMain {

	/**
	 * @param args
	 */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ask the user to enter two integers
        System.out.print("Enter the first integer: ");
        int num1 = scanner.nextInt();

        System.out.print("Enter the second integer: ");
        int num2 = scanner.nextInt();

        // 1) Compute sum, difference, and product
        int sum = num1 + num2;
        int diff = num1 - num2;
        int product = num1 * num2;

        // 4) Display all results
        System.out.println("\nResults:");
        System.out.println("Sum: " + sum);
        System.out.println("Difference: " + diff);
        System.out.println("Product: " + product);

        scanner.close();
    }
}