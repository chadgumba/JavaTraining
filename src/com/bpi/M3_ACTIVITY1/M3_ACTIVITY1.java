package com.bpi.M3_ACTIVITY1;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class M3_ACTIVITY1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        // 1) Create a List of Products with 5 Records
        List<String> products = new ArrayList<>();
        products.add("Laptop");
        products.add("Mouse");
        products.add("Keyboard");
        products.add("Monitor");
        products.add("Printer");

        // 2) Print all products
        System.out.println("All products:");
        for (int i = 0; i < products.size(); i++) {
               System.out.println((i + 1) + ". " + products.get(i));
           }


        // 3) Add a new product (Webcam) and remove one product (Mouse), then print the updated list
        products.add("Webcam");            // Add
        products.remove("Mouse");          // Remove by value
        System.out.println("\nAfter adding and removing products:");
        for (int i = 0; i < products.size(); i++) {
               System.out.println((i + 1) + ". " + products.get(i));
           }


        Scanner scanner = new Scanner(System.in);
        System.out.print("\nEnter product name to search: ");
        String searchTarget = scanner.nextLine().trim();

        // 4.1 Traditional for-loop (case-insensitive search)
        String matchedName = null;
        int matchedIndex = -1;
        for (int i = 0; i < products.size(); i++) {
            String item = products.get(i);
            if (item.equalsIgnoreCase(searchTarget)) {
                matchedName = item;       // preserve original capitalization
                matchedIndex = i;         // zero-based index
                break;
            }
        }

        // 4.2 contains() method (exact case-sensitive match)
        boolean foundByContains = products.contains(searchTarget);

        // Decide final result:
        // Prefer loop match (case-insensitive). If not found, fall back to contains().
        if (matchedName != null) {
            // Optional: show position info; but per requirement, just show found message
            System.out.println("Product found: " + matchedName);
        } else if (foundByContains) {
            // Exact case match via contains()
            System.out.println("Product found: " + searchTarget);
        } else {
            System.out.println("Product not found.");
        }

        // Close scanner (good practice)
        scanner.close();
    }
}
