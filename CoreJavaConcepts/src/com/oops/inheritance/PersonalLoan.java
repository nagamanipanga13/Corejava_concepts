package com.oops.inheritance;

public class PersonalLoan extends LoanImpl {
	void personalLoanDocInfo() {
		System.out.println("Personal Loan Documents has been submitted successfully !!");
	}

	public static void main(String[] args) {
		PersonalLoan pl = new PersonalLoan();
		System.out.println("Welcome to our bank!!!!!!!");
		double customer_Sal = pl.getSalary();
		int customer_Age = pl.getAge();
		int cibil = pl.getCibilScore();

		if (customer_Sal >= 1000000 && customer_Age >= 23 && cibil >= 300 && pl.getAadhar() && pl.getPan()
				&& pl.getPhone()) {
			System.out.println("Congratulations ....! Your are eligible for personal loan.");
			System.out.println("Rate Of Interest is " + pl.getRateOfInterest());
			pl.personalLoanDocInfo();
		} else {
			System.out.println("Sorry!! your are rejected");
		}

	}

}
