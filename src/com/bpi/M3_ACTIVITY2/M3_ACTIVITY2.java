package com.bpi.M3_ACTIVITY2;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class M3_ACTIVITY2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        // 1) Create a HashSet of Products with 5 initial data
        Set<String> products = new HashSet<>();
        products.add("Laptop");
        products.add("Monitor");        
        products.add("Mouse");
        products.add("Keyboard");
        products.add("Printer");
        
        
        // 2) Display the menu repeatedly until the user choose to exit
        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;

            while (running) {
                printMenu();
                int option = readInt(scanner);

                switch (option) {
                    case 1:
                        // 3.1 Search a product (case-insensitive)
                        System.out.print("Enter product name to search: ");
                        String searchTerm = scanner.nextLine().trim();
                        String found = findCaseInsensitive(products, searchTerm);
                        if (found != null) {
                            System.out.println("Product found: " + found);
                        } else {
                            System.out.println("Product not found.");
                        }
                        break;

                    case 2:
                        // 3.2 Add a product (avoid duplicates, case-insensitive check)
                        System.out.print("Enter product name to add: ");
                        String toAdd = scanner.nextLine().trim();
                        if (toAdd.isEmpty()) {
                            System.out.println("Invalid product name.");
                            break;
                        }
                        String existing = findCaseInsensitive(products, toAdd);
                        if (existing != null) {
                            System.out.println("Cannot add. Product already exists: " + existing);
                        } else {
                            boolean added = products.add(toAdd);
                            System.out.println(added
                                    ? "Product added: " + toAdd
                                    : "Product not added.");
                        }
                        break;

                    case 3:
                        // 3.3 Print all products and count (alphabetical, numbered)
                        if (products.isEmpty()) {
                            System.out.println("No products in the set.");
                        } else {
                            // Use a TreeSet for sorted display (case-insensitive order)
                            TreeSet<String> sorted = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
                            sorted.addAll(products);
                            System.out.println("All products:");
                            int i = 1;
                            for (String p : sorted) {
                                System.out.println(" " + p);
                            }
                            System.out.println("Total unique products: " + products.size());
                        }
                        break;

                    case 4:
                        // 3.4 Exit
                        System.out.println("Exiting... Goodbye!");
                        running = false;
                        break;

                    default:
                        System.out.println("Invalid option. Please choose 1–4.");
                }

                if (running) {
                    System.out.println(); // spacer between iterations
                }
            }
        }
    }

    // ----- Helpers -----

    private static void printMenu() {
        System.out.println("Select an option:");
        System.out.println("1. Search a product");
        System.out.println("2. Add a product");
        System.out.println("3. Print all products and count");
        System.out.println("4. Exit");
        System.out.print("Your choice (1-4): ");
    }

    private static int readInt(Scanner scanner) {
        String line = scanner.nextLine().trim();
        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            return -1; // triggers "Invalid option"
        }
    }

    /**
     * Finds a product in the set, case-insensitively.
     * Returns the matched product (with original capitalization) or null.
     */
    private static String findCaseInsensitive(Set<String> set, String target) {
        for (String item : set) {
            if (item.equalsIgnoreCase(target)) {
                return item;
            }
        }
        return null;
    }
}
