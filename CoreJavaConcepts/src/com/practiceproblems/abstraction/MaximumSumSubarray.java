package com.practiceproblems.abstraction;

/*2.Find the maximum sum of a contiguous subarray.
Input: [-2, 1, -3, 4, -1, 2, 1, -5, 4]
Output: 6*/
import java.util.Scanner;

public class MaximumSumSubarray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for (int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}
		// Brute Force Approach  Time Complexity=O(n^2)
		int maxSum = Integer.MIN_VALUE;
		int sum = Integer.MIN_VALUE;
		for (int i = 0; i < n; i++) {
			sum = arr[i];
			if (sum > maxSum) {
				maxSum = sum;
			}
			for (int j = i + 1; j < n; j++) {
				sum += arr[j];
				if (sum > maxSum) {
					maxSum = sum;
				}
			}

		}
		System.out.println("Brute Force Approach :Max subarray sum: " + maxSum);

		// Kadane's Algorithm Time Complexity=O(n)
		// [-3, 5, -2, 6]
		int curr_sum = 0;
		int maxsum = Integer.MIN_VALUE;
		for (int i = 0; i < n; i++) {
			curr_sum += arr[i];
			if (curr_sum > maxsum) {
				maxsum = curr_sum;
			}
			if (curr_sum < 0) {
				curr_sum = 0;
			}
		}
		System.out.println("Kadane's logic: max subarray sum : "+maxsum);

	}

}
