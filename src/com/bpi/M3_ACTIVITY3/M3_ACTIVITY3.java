package com.bpi.M3_ACTIVITY3;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class M3_ACTIVITY3 {

    private static final Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	        // 1) Create a Map of products with 5 initial records
	        Map<String, Double> products = new LinkedHashMap<>();
	        products.put("Laptop", 50000.00);
	        products.put("Monitor", 7000.00);
	        products.put("Mouse", 500.00);
	        products.put("Keyboard", 1000.00);
	        products.put("Printer", 6000.00);

	        // 2) Display a menu repeatedly until user chooses to exit
	        while (true) {
	            printMenu();
	            int choice = readInt("> ");

	            switch (choice) {
	                case 1 -> searchProduct(products);
	                case 2 -> addProduct(products);
	                case 3 -> printAllProductsAndPrices(products);
	                case 4 -> findCheapestProduct(products);
	                case 5 -> {
	                    System.out.println("Exiting... Goodbye!");
	                    return; // Exit the program
	                }
	                default -> System.out.println("Invalid option. Please choose 1-5.");
	            }
	            System.out.println(); // spacing
	        }
	    }


	    private static void printMenu() {
	        System.out.println("Select an option:");
	        System.out.println("1. Search a product");
	        System.out.println("2. Add a product");
	        System.out.println("3. Print all products and prices");
	        System.out.println("4. Find the cheapest product");
	        System.out.println("5. Exit");
	    }

	    // ---- Option 1: Search a product ----
	    private static void searchProduct(Map<String, Double> products) {
	        String name = readNonEmptyString("Enter product name to search: ");
	        Double price = products.get(name);
	        if (price == null) {
	            System.out.println("Product not found.");
	        } else {
	            System.out.printf("Product found. Price of " + "%s : %.2f%n", name, price);
	        }
	    }

	    // ---- Option 2: Add a product ----
	    private static void addProduct(Map<String, Double> products) {
	        String name = readNonEmptyString("Enter product name to add: ");
	        Double price = readPrice("Enter price: ");

	        if (products.containsKey(name)) {
	            System.out.printf(
	                "Warning: '%s' already exists at %.2f. Overwrite? (y/n): ",
	                name, products.get(name)
	            );
	            String confirm = scanner.nextLine().trim().toLowerCase();
	            if (!confirm.equals("y")) {
	                System.out.println("Add cancelled.");
	                return;
	            }
	        }
	        products.put(name, price);
	        System.out.printf("Product added: %s at %.2f%n", name, price);
	    }

	    // ---- Option 3: Print all products and prices ----
	    private static void printAllProductsAndPrices(Map<String, Double> products) {
	        if (products.isEmpty()) {
	            System.out.println("No products available.");
	            return;
	        }
	        System.out.println("All products and prices:");
	        products.forEach((n, p) -> System.out.printf(" %s : %.2f%n", n, p));
	        System.out.println("Total products: " + products.size());
	    }

	    // ---- Option 4: Find the cheapest product ----
	    private static void findCheapestProduct(Map<String, Double> products) {
	        if (products.isEmpty()) {
	            System.out.println("No products available.");
	            return;
	        }
	        String cheapestName = null;
	        Double cheapestPrice = null;

	        for (Map.Entry<String, Double> entry : products.entrySet()) {
	            if (cheapestPrice == null || entry.getValue() < cheapestPrice) {
	                cheapestName = entry.getKey();
	                cheapestPrice = entry.getValue();
	            }
	        }
	        System.out.printf("Cheapest product: %s at %.2f%n", cheapestName, cheapestPrice);
	    }

	    // ---- Input helpers with validation ----
	    private static int readInt(String prompt) {
	        while (true) {
	            System.out.print(prompt);
	            String line = scanner.nextLine().trim();
	            try {
	                return Integer.parseInt(line);
	            } catch (NumberFormatException e) {
	                System.out.println("Please enter a valid integer.");
	            }
	        }
	    }

	    private static Double readPrice(String prompt) {
	        while (true) {
	            System.out.print(prompt);
	            String line = scanner.nextLine().trim();
	            try {
	                double val = Double.parseDouble(line);
	                if (val < 0) {
	                    System.out.println("Price cannot be negative.");
	                } else {
	                    return val;
	                }
	            } catch (NumberFormatException e) {
	                System.out.println("Please enter a valid number (e.g., 99.99).");
	            }
	        }
	    }

	    private static String readNonEmptyString(String prompt) {
	        while (true) {
	            System.out.print(prompt);
	            String line = scanner.nextLine().trim();
	            if (!line.isEmpty()) return line;
	            System.out.println("Input cannot be empty.");
	        }
	    }
	}


