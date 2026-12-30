package com.Arrays;
/*Java:
1.Write a Java program to find the sum of all elements in a 2D array.
Input:
1  2  3
4  5  6
7  8  9
Output:Sum = 45*/
import java.util.Scanner;

public class SumOf2DArray {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		//System.out.println("Enter number");
		int n=sc.nextInt();
		
		int[][] arr=new int[n][n];
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				arr[i][j]=sc.nextInt();
				
			}
		}
		int sum=0;
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				sum+=arr[i][j];
			}
		}
		System.out.println("Sum of 2d array "+sum);
		

	}

}
