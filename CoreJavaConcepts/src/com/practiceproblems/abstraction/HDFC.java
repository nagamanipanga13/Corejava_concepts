package com.practiceproblems.abstraction;

/*Java:
1.Create an abstract class Bank with an abstract method getInterestRate().
Create two subclasses: SBI and HDFC.
Each subclass should return a different interest rate.
Calculate the interest based on the deposit amount and number of years.*/

abstract class Bank {
    abstract double getInterestRate();
}

class SBI extends Bank {

    @Override
    double getInterestRate() {
        return 1.5;
    }
}

public class HDFC extends Bank {

    @Override
    double getInterestRate() {
        return 2.0;
    }

    public static void main(String args[]) {

        double amount = 500;
        int time = 2;

        SBI s = new SBI();
        HDFC h = new HDFC();
        double roi_s=s.getInterestRate();
        double roi_h=h.getInterestRate();
        double sbiInterest = amount * time * roi_s / 100;
        double hdfcInterest = amount * time * roi_h / 100;

        System.out.println("SBI Simple Interest: " + sbiInterest);
        System.out.println("HDFC Simple Interest: " + hdfcInterest);
    }
}
