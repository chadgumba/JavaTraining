/**
 * 
 */
package ph.com.bpi.WhatsYourName;
import java.util.Scanner;

/**
 * 
 */
public class NameMain {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
        // Create a Scanner object to read input
        Scanner scanner = new Scanner(System.in);

        // Ask the user for their name
        System.out.print("What is your name? ");

        // Read the user's input
        String name = scanner.nextLine();

        // Output the answer
        System.out.println("Your name is: " + name);

        // Close the scanner
        scanner.close();
	}

}
