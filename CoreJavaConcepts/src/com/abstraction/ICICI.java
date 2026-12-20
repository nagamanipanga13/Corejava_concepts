package com.abstraction;


public class ICICI implements RBI {

    double balance = 20000;

    public void deposit(double amount) {
        balance = balance + amount;
        System.out.println("ICICI Deposited: " + amount);
    }

    public void withdraw(double amount) {
        if (balance - amount >= minimumBalance) {
            balance = balance - amount;
            System.out.println("ICICI Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance");
        }
    }

    public void checkBalance() {
        System.out.println("ICICI Balance: " + balance);
    }

    public void calculateInterest(double amount) {
        double interest = amount * 8 / 100;
        System.out.println("ICICI Interest: " + interest);
    }
}