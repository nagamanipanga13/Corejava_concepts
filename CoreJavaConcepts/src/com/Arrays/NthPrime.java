package com.Arrays;

import java.util.Scanner;

public class NthPrime {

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
