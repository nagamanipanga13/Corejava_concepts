package com.logicalstatements;

import java.util.Scanner;

/*3.Write a Java program to check whether the given number is an Armstrong number or not.
Example:
- Input: 153
- Output: Armstrong Number*/
/*
import java.util.Scanner;

public class ArmStrong {

/*	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int n=sc.nextInt();
		if(isArm(n)) {
			System.out.println("Given number is armstrong nuber");
		}else System.out.println("Given number is not a armstrong");
	}
	static boolean isArm(int n) {
		boolean status=false;
		String s=Integer.toString(n);
		int c=s.length();
		int n1=n;
		int r=0;
		int sum=0;
		while(n>0) {
			r=n%10;
			n/=10;
			sum=(int)(sum+Math.pow(r, c));
			
		}
		if(sum==n1) {
			status=true;
		}
		return status;
	}

}*/
//*******************************
/*2.Write a Java program to check whether the given number is Armstrong number or not 
 * without using any predefined methods.*/
 public class ArmStrong{
	 public static void main(String args[]) {
		 Scanner sc=new Scanner(System.in);
		 System.out.println("Enetr a number");
		 int n=sc.nextInt();
		 if(isArm(n)) {
			 System.out.println("Given number is armstrong");
		 }else System.out.println("Not a armstrong");
		 
	 }
	 static boolean isArm(int n) {
		 boolean status=false;
		 String s=Integer.toString(n);
		 int c=s.length();
		 int sum=0;
		 int n1=n;
		 while(n>0) {
			 int p=1;
			 int r=n%10;
			 n/=10;
			 for(int i=1;i<=c;i++) {
				 p*=r;
			 }
			 sum+=p;
			 
		 }
		 if(sum==n1) {
			 status=true;
		 }
		 return status;
		 
	 }
 }





















