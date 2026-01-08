package com.bpi.M4_ACTIVITY4;


public class AccountValidator {

    /**
     * Validates an account number.
     * @param accountNumber the account number string to validate
     * @throws Exception if the length is not 10 digits
     * @throws NullPointerException if accountNumber is null
     */
    public void validateAccountNumber(String accountNumber) throws Exception {
        if (accountNumber == null) {
            throw new NullPointerException("Cannot be null");
        }
        if (accountNumber.length() != 10) {
            throw new Exception("Must be 10 digits");
        }
        // If valid
        System.out.println("Valid account: " + accountNumber);
    }

    public static void main(String[] args) {
        AccountValidator validator = new AccountValidator();

        // Test case 1: valid (should pass)
        try {
            validator.validateAccountNumber("1234567890");
        } catch (NullPointerException npe) {
            System.out.println("Error: " + npe.getMessage());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Test case 2: invalid (too short)
        try {
            validator.validateAccountNumber("123");
        } catch (NullPointerException npe) {
            System.out.println("Error: " + npe.getMessage());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Test case 3: invalid (null)
        try {
            validator.validateAccountNumber(null);
        } catch (NullPointerException npe) {
            System.out.println("Error: " + npe.getMessage());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}