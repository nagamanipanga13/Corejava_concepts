package com.logicalstatements;

// A prime number is a natural number greater than 1 that is divisible only by 1 and itself.
// WAP to check whether given number is prime or not..?
import java.util.Scanner;

/*
public class PrimeNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number :");
		int n=sc.nextInt();
		if(isPrime(n)) {
			System.out.println("given number is prime number");
		}else System.out.println("given number is not a prime number");
	}
	static boolean isPrime(int n) {
	if(n<=1){
	return false;
		boolean status=true;
		for(int i=2;i<n;i++) {
			if(n%i==0) {
				status=false;
			}
		}
		return status;
	}

}*/
//***************************
/*
// WAP to print prime numbers upto n..;

public class PrimeNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number :");
		int n=sc.nextInt();
		for(int i=1;i<n;i++) {
		if(isPrime(i)) {
			System.out.println("Prime Numbers are :"+i);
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
			}
		}
		return status;
	}

}
**************************************  */
// WAP Nth Prime number
public class PrimeNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("ENter Nth number");
		int input = sc.nextInt();// Nth number
		int n = 1;
		int count = 0;
		while (n > 0) {
			if (isPrime(n)) {
				count++;
			}
			if (count == input) {
				System.out.println("Nth prime number :" + n);
				break;
			}
			n++;
		}
	}

	static boolean isPrime(int n) {
		if (n <= 1) {
			return false;
		}
		boolean status = true;
		for (int i = 2; i <= n / 2; i++) {
			if (n % i == 0) {
				status = false;
			}
		}
		return status;

	}
}
