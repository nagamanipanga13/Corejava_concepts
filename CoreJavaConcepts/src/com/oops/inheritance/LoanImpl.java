package com.oops.inheritance;

import java.util.Scanner;

public class LoanImpl {
	Scanner sc = new Scanner(System.in);

	double getSalary() {
		System.out.println("Enter your salary");
		double salary = sc.nextDouble();
		return salary;
	}

	int getAge() {
		System.out.println("Enter your age");
		int age = sc.nextInt();
		return age;
	}

	int getCibilScore() {
		System.out.println("Enter your Cibil Score");
		int cibil = sc.nextInt();
		return cibil;
	}

	int getRateOfInterest() {
		System.out.println("Validating your cibil score");
		int cibil = getCibilScore();
		int roi = 14; // rate of interest -- roi
		if (cibil >= 750 && cibil <= 950) {
			System.out.println("Your cibil score is exellent");
			roi = roi - 5;
		} else if (cibil >= 700 && cibil < 750) {
			System.out.println("Your cibil score is Good");
			roi = roi - 4;
		} else if (cibil >= 650 && cibil < 700) {
			System.out.println("Your cibil score is Average");
			roi = roi - 3;
		} else if (cibil >= 300 && cibil < 650) {
			System.out.println("Your cibil score is exellent");
			roi = roi - 1;
		} else
			System.out.println("Invalid cibil score");
		return roi;
	}

	boolean getAadhar() {
		System.out.println("Enter your aadhar number");
		String aadhar = sc.next();
		boolean isValid = aadhar.matches("[2-8]{1}[0-9]{11}"); // this returns true or false.. matches ---return boolean
		return isValid;
	}

	boolean getPan() {
		System.out.println("Enter your pan card");
		String pan = sc.next();
		boolean isValid = pan.matches("[A-Z/a-z]{5}[0-9]{4}[A-Z/a-z]");
		return isValid;
	}

	boolean getPhone() {
		System.out.println("Enter your phone number");
		String phone = sc.next();
		boolean isValid = phone.matches("[6-9]{1}[0-9]{9}");
		return isValid;
	}

}
