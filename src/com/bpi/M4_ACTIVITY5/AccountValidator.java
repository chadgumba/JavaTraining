package com.bpi.M4_ACTIVITY5;

public class AccountValidator {

    /**
     * Step 1: TWO Custom Exception Classes
     * - InvalidAccountNumberException: CHECKED (extends Exception)
     * - InvalidAccountFormatException: UNCHECKED (extends RuntimeException)
     */
    public static class InvalidAccountNumberException extends Exception {
        public InvalidAccountNumberException(String message) {
            super(message);
        }
    }

    public static class InvalidAccountFormatException extends RuntimeException {
        public InvalidAccountFormatException(String message) {
            super(message);
        }
    }

    /**
     * Step 3: validateAccountNumber(String accountNumber)
     * - throws InvalidAccountNumberException (checked)
     * - Perform validations in order:
     *   1) Null check -> throw NullPointerException
     *   2) Format check -> throw InvalidAccountFormatException
     *   3) Length == 10 -> else throw InvalidAccountNumberException
     *   4) If valid: print "Valid account number: [accountNumber]"
     */
    public static void validateAccountNumber(String accountNumber) throws InvalidAccountNumberException {
        // 1) Check for null
        if (accountNumber == null) {
            throw new NullPointerException("Account number cannot be null");
        }

        // 2) Check format: must contain only digits
        for (char c : accountNumber.toCharArray()) {
            if (!Character.isDigit(c)) {
                throw new InvalidAccountFormatException("Account number must contain only digits");
            }
        }

        // 3) Check length: must be exactly 10
        if (accountNumber.length() != 10) {
            throw new InvalidAccountNumberException("Account number must be exactly 10 digits");
        }

        // 4) If valid
        System.out.println("Valid account number: " + accountNumber);
    }

    /**
     * Step 4: Helper method to avoid repeating try-catch blocks.
     * - Print test name
     * - Call validateAccountNumber inside try
     * - Catch: InvalidAccountNumberException, InvalidAccountFormatException, NullPointerException
     * - Print messages with prefixes to match Expected Output:
     *   - Length (checked) -> "Error: ..."
     *   - Format and Null (unchecked & NPE) -> "Warning: ..."
     */
    public static void testValidation(String testName, String accountNumber) {
        System.out.println(testName);
        try {
            validateAccountNumber(accountNumber);
        } catch (InvalidAccountNumberException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InvalidAccountFormatException e) {
            System.out.println("Warning: " + e.getMessage());
        } catch (NullPointerException e) {
            System.out.println("Warning: " + e.getMessage());
        }
    }

    /**
     * Step 5: main() - test FIVE cases
     */
    public static void main(String[] args) {
        System.out.println("=== Account Number Validation Test ===");

        // 1. "1234567890" - valid
        testValidation("\nTest 1: Valid account (1234567890)", "1234567890");

        // 2. "123" - too short
        testValidation("\nTest 2: Too short (123)", "123");

        // 3. "12345ABC90" - contains letters
        testValidation("\nTest 3: Contains letters (12345ABC90)", "12345ABC90");

        // 4. "1234 567890" - contains space
        testValidation("\nTest 4: Contains space (1234 567890)", "1234 567890");

        // 5. null - null value
        testValidation("\nTest 5: Null value", null);
    }
}
