package com.bpi.M4_ACTIVITY3;

public class ATMTransaction {

    // 2. Method: checkBalance(String accountNumber, double balance)
    public static void checkBalance(String accountNumber, double balance) {
        try {
            System.out.println("Processing balance inquiry...");

            // Get account type from first character
            // (Order chosen to ensure empty strings throw StringIndexOutOfBoundsException as required)
            char accountType = accountNumber.charAt(0);

            // Validate account number format by converting to integer
            Integer.parseInt(accountNumber);

            // Determine account type name
            if (accountType == '1') {
                System.out.println("Account Type: Savings");
            } else if (accountType == '2') {
                System.out.println("Account Type: Checking");
            } else {
                System.out.println("Account Type: Unknown");
            }

            // Print account details
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Current Balance: P" + balance);
            System.out.println("Balance inquiry successful!");

        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid account number format! Account numbers must be numeric.");
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("Error: Invalid account number format! Account number is empty.");
        } finally {
            System.out.println("\n========== RECEIPT ==========");
            System.out.println("Transaction Date: December 3, 2025");
            System.out.println("Transaction Type: Balance Inquiry");
            System.out.println("ATM Location: Main Branch");
            System.out.println("Thank you for banking with us!");
            System.out.println("==============================\n");
        }
    }

    // 3. Main method to test four scenarios
    public static void main(String[] args) {
    	System.out.println("=== ATM BALANCE INQUIRY SYSTEM ===");
    	
        // Valid Savings account (success)
    	System.out.println("\n--- Test Case 1: Valid Savings Account ---");
        checkBalance("100123456", 15000.00);

        // Valid Checking account (success)
        System.out.println("\n--- Test Case 2: Valid Checking Account ---");
        checkBalance("200987654", 25000.00);

        // NumberFormatException (invalid format)
        System.out.println("\n--- Test Case 3: Invalid Account Number Format ---");
        checkBalance("ABC12345", 15000.00);

        // StringIndexOutOfBoundsException (empty string)
        System.out.println("\n--- Test Case 4:  Empty Account Number ---");
        checkBalance("", 15000.00);
    }
}

