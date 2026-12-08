package com.oops.inheritance;

import java.util.Scanner;

public class HomeLoan extends LoanImpl{
	void homeLoanDocInfo() {
		System.out.println("Home Loan Documents has been submitted successfully !!");
	}
	double getPropertyValue() {
		System.out.println("Enter your property value");
		double property=sc.nextDouble();
		return property;
		
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		HomeLoan hl=new HomeLoan();
		System.out.println("Welcome to our bank!!!!!!!");
		double customer_Sal = hl.getSalary();
		int customer_Age = hl.getAge();
		int cibil = hl.getCibilScore();
		double property=hl.getPropertyValue();

		if (customer_Sal >= 1000000 && customer_Age >= 23 && cibil >= 300 && hl.getAadhar() && hl.getPan()
				&& hl.getPhone() && property>=1000000) {
			System.out.println("Congratulations ....! Your are eligible for personal loan.");
			System.out.println("Rate Of Interest is " + hl.getRateOfInterest());
			hl.homeLoanDocInfo();
		} else {
			System.out.println("Sorry!! your are rejected");
		}

	}

}
