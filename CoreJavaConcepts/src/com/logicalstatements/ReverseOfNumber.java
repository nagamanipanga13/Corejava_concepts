package com.logicalstatements;
/*2.Write a Java program to reverse the given number.
Example:
- Input: 12345
- Output: Reverse: 54321*/
import java.util.Scanner;

public class ReverseOfNumber {
/*
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		System.out.println("reverse a number:" +reverse(n));

	}*/
	static int reverse(int n) {
		int r=0;
		int rev=0;
		while(n>0) {
			r=n%10;
			n=n/10;
			rev=rev*10+r;
		}
		return rev;
	}

}
