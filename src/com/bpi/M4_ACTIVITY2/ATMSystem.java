package com.bpi.M4_ACTIVITY2;

public class ATMSystem {

    // 2. Array of balances
    private static double[] accounts = {10000, 15000, 20000};

    // 3. Method: processWithdrawal(String accountIndex, String amountInput)
    public static void processWithdrawal(String accountIndex, String amountInput) {
        System.out.println("Account = " + accountIndex + ", Amount = " + amountInput);

        try {
            // Parse accountIndex to int
            int index = Integer.parseInt(accountIndex);

            // Get balance from array
            double balance = accounts[index];

            // Parse amountInput to double
            double amount = Double.parseDouble(amountInput);

            // Check funds
            if (amount > balance) {
            	double newBalance = balance - amount;
                accounts[index] = newBalance; // update balance
                System.out.printf("Current balance: P%.2f%n", balance);
                System.out.printf("Withdrawal: P%.2f%n", amount);
            	System.out.printf("Insufficient funds! Cannot withdraw P%.2f%n", amount);
            } else if (amount < 0) {
                System.out.println("Result: Invalid input (negative amount)");
            } else {
                double newBalance = balance - amount;
                accounts[index] = newBalance; // update balance
                System.out.printf("Current balance: P%.2f%n", balance);
                System.out.printf("Withdrawal: P%.2f%n", amount);
                System.out.printf("New balance: P%.2f%n", newBalance);
                System.out.printf("Withdrawal successful!\n");
            }

        // 4. Catch blocks
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid input");
            System.out.println("Pls enter valid numbers.\n");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Account not found");
            System.out.println("Invalid account index.\n");
        } catch (Exception e) {
            System.out.println("Error: Transaction failed");
        }
    }

    // 5. Test scenarios in main
    public static void main(String[] args) {
        System.out.println("=== ATM Withdrawal System ===");

        // Scenario 1: Account "1", Amount "5000" --> Success
        System.out.println("\n--- Test 1: Valid Withdrawal ---");
        processWithdrawal("1", "5000");

        // Scenario 2: Account "abc", Amount "5000" --> NumberFormatException
        System.out.println("\n--- Test 2: Invalid Account Index ---");
        processWithdrawal("abc", "5000");

        // Scenario 3: Account "10", Amount "5000" --> ArrayIndexOutOfBoundsException
        System.out.println("\n--- Test 3: Account Not Found ---");
        processWithdrawal("10", "5000");

        // Scenario 4: Trigger unexpected error (catch-all) by passing null amount
        // You asked for a fourth scenario; to exercise the catch-all,
        // passing null causes a NullPointerException during parsing.
        System.out.println("\n--- Test 4: Insufficient Funds ---");
        processWithdrawal("1", "20000");

        // (Optional) If you intended an insufficient funds case:
        // processWithdrawal("1", "50000");

        System.out.println("\n=== All tests completed ===");
    }
}


