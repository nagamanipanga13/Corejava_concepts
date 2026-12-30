package com.Arrays;

import java.util.Scanner;

/*Java:
1.Write a Java program to find all the leaders in a given array. 
An element is called a leader if it is greater than or equal to all the elements present on its right side. The rightmost element is always considered a leader.

Example 1:
Input: {16, 17, 4, 3, 5, 2}
Output: 17 5 2

Example 2:
Input: {10, 20, 30, 40, 50}
Output: 50

Example 3:
Input: {50, 40, 30, 20, 10}
Output: 50 40 30 20 10*/
public class Leader {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size of an array");
		int n = sc.nextInt();
		int[] arr = new int[n];
		for (int i = 0; i < n; i++) {
			arr[i] = sc.nextInt(); // 3 5 1 4
		}
		System.out.println("Leaders Of an array :");
		for (int i = 0; i < n - 1; i++) {
			boolean l = true;// 3 5 1 4
			for (int j = i + 1; j < n; j++) {
				if (arr[i] < arr[j]) {
					l = false;
					break;
				}
	
			}
			if (l) {
				System.out.print(arr[i] + " ");
			}
		}
		System.out.print(arr[n - 1]);
	}

}
