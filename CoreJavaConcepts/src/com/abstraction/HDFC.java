package com.abstraction;


public class HDFC implements RBI {

    double balance = 10000;

    public void deposit(double amount) {
        balance = balance + amount;
        System.out.println("HDFC Deposited: " + amount);
    }

    public void withdraw(double amount) {
        if (balance - amount >= minimumBalance) {
            balance = balance - amount;
            System.out.println("HDFC Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance");
        }
    }

    public void checkBalance() {
        System.out.println("HDFC Balance: " + balance);
    }

    public void calculateInterest(double amount) {
        double interest = amount * 7 / 100;
        System.out.println("HDFC Interest: " + interest);
    }
}