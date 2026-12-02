package com.logicalstatements;

import java.util.Scanner;
//2.Write a Java program to check whether a given number is a Neon Number or not.
//Note:A number is called a Neon Number if the sum of the digits of its square is equal to the original number.
//Input:9
// Output:9 is a Neon Number
public class NeonNumbers {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		if(isNeon(n)) {
			System.out.println("Given number is neon number");
		}else System.out.println("Given number is not neon number");

	}
	static boolean isNeon(int n) {
		boolean status=false;
		int sum=0;
		int temp=n;
		int r=0;
		// int sq=(int)(Math.pow(n, 2));
		//int sq=n*n;
		int p=2;
		int sq=1;
		for(int i=1;i<=p;i++) {
			sq*=n;
		}

		while(sq>0) {
			r=sq%10;
			sq/=10;
			sum+=r;
			
		}
		if(sum==temp) {
			status=true;
		}
		return status;
	}

}
