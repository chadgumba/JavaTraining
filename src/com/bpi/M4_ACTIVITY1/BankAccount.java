package com.bpi.M4_ACTIVITY1;

public class BankAccount {

    // Method to get account name based on account number
    public String getAccountName(String accountNumber) {
        if ("ACC-001".equals(accountNumber)) {
            return "Juan Dela Cruz";
        } else if ("ACC-002".equals(accountNumber)) {
            return "Maria Santos";
        } else {
            return null;
        }
    }

    // Test case method
    public static void testCase(String accountNumber) {
        System.out.println("Looking up account: " + accountNumber);
        BankAccount account = new BankAccount();

        try {
            String name = account.getAccountName(accountNumber);
            String upperName = name.toUpperCase(); // This will throw NullPointerException if name is null
            System.out.println("Account holder: " + upperName + "\n");
        } catch (NullPointerException e) {
            System.out.println("Error: Account not found!");
        }
    }

    // Main method
    public static void main(String[] args) {
        System.out.println("=== Bank Account Name Display ===\n");

        // Test valid account
        testCase("ACC-001");

        // Test invalid account
        testCase("ACC-999");

        System.out.println("\n=== Program Completed Successfully! ===");
    }
}
