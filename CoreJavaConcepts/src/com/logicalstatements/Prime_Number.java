package com.logicalstatements;

import java.util.Scanner;

public class Prime_Number {
/*
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int n=sc.nextInt();
		if(isPrime(n)) {
			System.out.println("Given number is prime number");
		}else System.out.println("Given number is not a prime number");

	}
	static boolean isPrime(int n) {
		if(n<=1) {
			return false;
		}
		boolean status=true;
		for(int i=2;i<n;i++) {
			if(n%i==0) {
				status=false;
				break;
			}
		}
		return status;
	}*/
	//***********************************************
	//  2) using arrays
	/*
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Array size");
		int n=sc.nextInt();
		int a[]=new int[n];
		System.out.println("Enter Values:");
		for(int i=0;i<n;i++) {
			a[i]=sc.nextInt();
		}
		for(int num:a) {
			
			if(isPrime(num)) {
				System.out.print(num+" ");
			}
		}
	}
	static boolean isPrime(int n) {
		if(n<=1) {
			return false;
		}
		boolean status=true;
		for(int i=2;i<n;i++) {
			if(n%i==0) {
				status=false;
				break;
			}
		}
		return status;
	}
	*/
	//******************************
	
	// 3)WAP a java program to print prime numbers between range 
	
	//**********************************************
	
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int n=sc.nextInt();
		for(int i=1;i<=n;i++) {
			if(isPrime(i)) {
				System.out.print(i+" ");
			}
		}
	}
	static boolean isPrime(int n) {
		if(n<=1) {
			return false;
		}
		
		for(int i=2;i<n;i++) {
			if(n%i==0) {
				return false;
			}
		}
		return true;
	}

}
