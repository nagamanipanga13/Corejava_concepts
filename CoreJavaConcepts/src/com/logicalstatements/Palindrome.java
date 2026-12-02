package com.logicalstatements;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number :");
		int n=sc.nextInt();
		if(isPal(n)) {
			System.out.println("Given number is palindrome");
		}else System.out.println("Not a palindrome");

	}
	static boolean isPal(int n) {
		boolean status=false;
		int r=0;
		int rev=0;
		int n1=n;
		while(n>0) {
			r=n%10;
			n=n/10;
			rev=rev*10+r;
		}
		if(rev==n1) {
			status=true;
		}
		return status;
	}

}
