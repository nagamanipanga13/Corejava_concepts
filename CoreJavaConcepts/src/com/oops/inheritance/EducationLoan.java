package com.oops.inheritance;

import java.util.Scanner;

public class EducationLoan extends LoanImpl {

	double getPropertyValue() {
		System.out.println("Enter your property value");
		double property = sc.nextDouble();
		return property;

	}

	void educationLoanDocInfo() {
		System.out.println("Education Loan Documents has been submitted successfully !!");
	}

	boolean getUniversityName() {
		System.out.println("Enter University Nmae");
		String universityName = sc.nextLine();
		if (universityName.equalsIgnoreCase("Harvard University")
				|| universityName.equalsIgnoreCase("University of Oxford")
				|| universityName.equalsIgnoreCase("University of Toronto")
				|| universityName.equalsIgnoreCase("University of Melbourne")) {
			return true;

		}
		return false;

	}

	boolean getCourseName() {
		System.out.println("Enter Course Name");
		String courseName = sc.nextLine();
		if (courseName.equalsIgnoreCase("MS Computer Science") || courseName.equalsIgnoreCase("MS Data Science")
				|| courseName.equalsIgnoreCase("MBA") || courseName.equalsIgnoreCase("MS Information Technology")) {

			return true;

		}
		return false;
	}

	int getDuration() {
		System.out.println("Enter your course duration");
		int d = sc.nextInt();
		return d;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		EducationLoan el = new EducationLoan();

		System.out.println("Welcome to our bank!!!!!!!");
		double customer_Sal = el.getSalary();
		int customer_Age = el.getAge();
		int cibil = el.getCibilScore();
		double property = el.getPropertyValue();
		int duration = el.getDuration(); // in months

		if (customer_Sal >= 1000000 && customer_Age >= 23 && cibil >= 300 && el.getAadhar() && el.getPan()
				&& el.getPhone() && property >= 1000000 && el.getUniversityName() && el.getCourseName() && duration > 12
				&& duration <= 24) {
			System.out.println("Congratulations ....! Your are eligible for Education loan.");
			System.out.println("Rate Of Interest is " + el.getRateOfInterest());
			el.educationLoanDocInfo();
		} else {
			System.out.println("Sorry!! your are rejected");
		}

	}

}
