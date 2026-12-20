package com.abstraction;


public interface RBI {

    // Variables
    public static final String countryName = "India";
    public static final int minimumBalance = 1000;

    // Abstract methods
    public abstract void deposit(double amount);

    public abstract void withdraw(double amount);

    public abstract void checkBalance();

    public abstract void calculateInterest(double amount);

    // Default method
    default void customerSupport() {
        System.out.println("RBI provides customer support guidelines");
        securityValidation();
    }

    // Static method
    static void bankingRegulations() {
        System.out.println("Country Name: " + countryName);
        System.out.println("Minimum Balance: " + minimumBalance);
        commonRules();
    }

    // Private method
    private void securityValidation() {
        System.out.println("Security validation completed");
    }

    // Private static method
    private static void commonRules() {
        System.out.println("All banks must follow RBI rules");
    }
}
