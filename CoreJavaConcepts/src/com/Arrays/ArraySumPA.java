package com.Arrays;

import java.util.Scanner;

/*Java:
1.Write a Java program to convert the input array into the expected output without using another array.
Input:int[] arr = {10, 20, 30, 40, 50, 60};
Output:[30, 40, 60, 80, 100, 110]*/

public class ArraySumPA {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for (int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}
		sumArray(arr);
		for (int i = 0; i < n; i++) {
			System.out.print(arr[i] + " ");
		}

	}

	static void sumArray(int[] arr) {
		int pre = arr[0];
		for (int i = 0; i < arr.length; i++) {
			int cur = arr[i];
			if (i == 0) {
				arr[i] = cur + arr[i + 1];
			} else if (i == arr.length - 1) {
				arr[i] = cur + pre;
			} else {
				arr[i] = pre + arr[i + 1];
			}
			pre = cur;
		}

	}

}
