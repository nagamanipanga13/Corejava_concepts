package com.Arrays;

import java.util.Scanner;

/*3.Write a Java program to find the sum of all elements in an array.
Input:[1,2,3,4]
Output:10*/
public class SumOfNumbers {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int arr[]=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		int sum=0;
		for(int a:arr) {
			sum+=a;
		}
		System.out.println(sum);
		System.out.println("reverse Of an array");
		for(int i=arr.length-1;i>=0;i--) {
			System.out.print(arr[i]+" ");
		}

	}

}
