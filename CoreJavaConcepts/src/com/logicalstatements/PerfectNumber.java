package com.logicalstatements;

import java.util.*;
/*
// A number is said to be perfect if sum of all its factors excluding the number itself is equal to the number. 
// 1) WAP to print given number is perfect number or not...?
public class PerfectNumber {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt(); //5
		/*if (isPerfect(n)) {
			System.out.println("Given Number is Perfect number");
		} else
			System.out.println("Given number is not a perfect number");
	}
	static boolean isPerfect(int n) {
		boolean status = false;
		int sum = 0;
		for (int i = 1; i < n; i++) {
			if (n % i == 0) {
				sum += i;
			}
		}
		if (sum == n) {
			status = true;
		}
		return status;
	}

} 
 ******************************************************
 //2) n=10..;  print perfect numbers upto n;?
public class PerfectNumber {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		for (int i = 1; i < n; i++) {
			if (isPerfect(i)) {
				System.out.println("Perfect Numbers are :" + i);
			}
		}

	}

	static boolean isPerfect(int n) {
		boolean status = false;
		int sum = 0;
		for (int i = 1; i < n; i++) {
			if (n % i == 0) {
				sum += i;
			}
		}
		if (sum == n) {
			status = true;
		}
		return status;
	}
} 
**********************************
// WAP TO PRINT NTH PRIME NUMBER; within range
// INPUT:3   O/P :496
class PerfectNumber{
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt(); // range like upto 30....
		int in=sc.nextInt();  // nth numner like n=2 ...2nd perfect number
		int count=0;
		for(int i=1;i<n;i++) {
			if(isPerfect(i)) {
				count++;
			}
			if(count==2) {
				System.out.println("2nd perfect number :"+i);
				break;
			}
		}
	}
	static boolean isPerfect(int n) {
		boolean status = false;
		int sum = 0;
		for (int i = 1; i < n; i++) {
			if (n % i == 0) {
				sum += i;
			}
		}
		if (sum == n) {
			status = true;
		}
		return status;
	}
} */
// *************************************
// WAP to print nth perfect number.....without range
// input:4    4th perfect number is:8128
class PerfectNumber{
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Nth perfect number :");
		int nthnumber=sc.nextInt();
		int n=1;
		int count=0;
		while(n>0) {
			if(isPerfect(n)) {
				count++;
			}
			if(count==nthnumber) {
				System.out.println(nthnumber+"Perfect Number is : "+n);
				break;
			}
			n++;
		}
	}
	static boolean isPerfect(int n) {
		boolean status=false;
		int sum=0;
		for(int i=1;i<n;i++) {
			if(n%i==0) {
				sum+=i;
			}
		}
		if(sum==n) {
			status=true;
		}
		return status;
	}
}
