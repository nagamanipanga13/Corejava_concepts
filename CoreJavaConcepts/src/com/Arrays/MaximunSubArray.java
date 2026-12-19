
package com.Arrays;

import java.util.Scanner;

public class MaximunSubArray {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int k = sc.nextInt();

        // Normal SubArray

        int maxSum;
        int sum = 0;

        for (int i = 0; i < k; i++) {
            sum += arr[i];
        }

        maxSum = sum;

        for (int i = k; i < arr.length; i++) {

            sum = sum - arr[i - k] + arr[i];

            if (sum > maxSum) {
                maxSum = sum;
            }
        }

        System.out.println("Normal SubArray Maximum Sum = " + maxSum);


        // Cyclic SubArray

        sum = 0;

        for (int i = 0; i < k; i++) {
            sum += arr[i];
        }

        maxSum = sum;

        for (int i = 1; i < n; i++) {

            sum = sum - arr[i - 1];

            int nextIndex = i + k - 1;

            if (nextIndex < arr.length) {
                sum += arr[nextIndex];
            }
            else {
                sum += arr[nextIndex - arr.length];
            }

            if (sum > maxSum) {
                maxSum = sum;
            }
        }

        System.out.println("Cyclic SubArray Maximum Sum = " + maxSum);

 
    }
}
