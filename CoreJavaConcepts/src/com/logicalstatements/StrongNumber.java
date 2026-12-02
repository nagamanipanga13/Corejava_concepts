package com.logicalstatements;

import java.util.Scanner;

/*A strong number is a number whose sum of the factorials of its individual digits equals the original number itself.
Examples
• 145: 1! + 4! + 5! = 1 + 24 + 120 = 145.*/
public class StrongNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int n=sc.nextInt();
		if(strong(n)) {
			System.out.println("Given number is Strong number");
		}else {
			System.out.println("Given number is not a strong number");
		}
		

	}
	/*static boolean strong(int n) {
		boolean status=false;
		int sum=0;
		int r;
		int n1=n;
		while(n>0) {
			r=n%10;
			n/=10;
			int f=factorial(r);
			sum+=f;
			
		}
		if(sum==n1) {
			status=true;
		}
		
		return status;
	}
	static int factorial(int n) {
		int fact=1;
		for(int i=1;i<=n;i++) {
				fact*=i;
			
		}
		return fact;
	}*/
	static boolean strong(int n) {
		boolean status=false;
		int n1=n;
		int sum=0;
		
		
		while(n>0) {
			int r=n%10;
			n/=10;
			int fact=1;
			for(int i=1;i<=r;i++) {
				
				fact*=i;
			}
			sum+=fact;
			
		}
		if(sum==n1) {
			status=true;
		}
		return status;
	}

}
