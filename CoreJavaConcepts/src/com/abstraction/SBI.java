package com.abstraction;


public class SBI implements RBI {

    double balance = 15000;

    public void deposit(double amount) {
        balance = balance + amount;
        System.out.println("SBI Deposited: " + amount);
    }

    public void withdraw(double amount) {
        if (balance - amount >= minimumBalance) {
            balance = balance - amount;
            System.out.println("SBI Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance");
        }
    }

    public void checkBalance() {
        System.out.println("SBI Balance: " + balance);
    }

    public void calculateInterest(double amount) {
        double interest = amount * 6 / 100;
        System.out.println("SBI Interest: " + interest);
    }
}