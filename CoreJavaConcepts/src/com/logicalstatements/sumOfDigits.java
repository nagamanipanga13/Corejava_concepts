package com.logicalstatements;

public class sumOfDigits {

	/*
	1.Write a Java program to find the sum of digits in a given number.
	Example:
	- Input: 1234
	- Output: Sum of digits: 10 */

	// import java.util.Scanner;
	/*
	public class sumofDigits {

		public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter a number");
			int n=sc.nextInt();
			System.out.println("Sum of digits :"+sumOfDigit(n));

		} */
		 int sumOfDigit(int n) {
			int r=0;
			int sum=0;
			while(n>0) {
				r=n%10;
				n=n/10;
				sum+=r;
			}
			return sum;
		}

	} 




