package com.abstraction;



public class Bank {

    public static void main(String[] args) {

        RBI h = new HDFC();

        h.deposit(5000);
        h.withdraw(2000);
        h.checkBalance();
        h.calculateInterest(10000);
        h.customerSupport();

        System.out.println("----------------");

        RBI s = new SBI();

        s.deposit(3000);
        s.withdraw(1000);
        s.checkBalance();
        s.calculateInterest(10000);
        s.customerSupport();

        System.out.println("----------------");

        RBI i = new ICICI();

        i.deposit(4000);
        i.withdraw(2000);
        i.checkBalance();
        i.calculateInterest(10000);
        i.customerSupport();

        System.out.println("----------------");

        RBI.bankingRegulations();
    }
}