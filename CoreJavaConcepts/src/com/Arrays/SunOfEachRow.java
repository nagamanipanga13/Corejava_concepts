package com.Arrays;

import java.util.Scanner;

/*2.Write a Java program to calculate the sum of each row in a 2D array.
Input:
1  2  3
4  5  6
7  8  9
Output:

Row 1 Sum = 6
Row 2 Sum = 15
Row 3 Sum = 24*/
public class SunOfEachRow {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int[][] arr=new int[n][n];
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				arr[i][j]=sc.nextInt();
				
			}
		}
		for(int i=0;i<arr.length;i++) {
			int sum=0;
			for(int j=0;j<arr[i].length;j++) {
				sum+=arr[i][j];
			}
			System.out.println("Row "+ (i+1)+ " Sum :"+sum);
		}

	}

}
