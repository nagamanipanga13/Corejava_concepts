package com.Arrays;

import java.util.Scanner;

public class PrintNumbers {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("ENter Size of an array:");
		int n=sc.nextInt();
		int [] arr=new int[n];
		// take values from the console
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		//representing
		//using for each loop
		System.out.println("Printing the values using for each loop");
		for(int num:arr) {
			System.out.println(num);
		}
		// using for loop
		System.out.println("Printing the values using for loop");
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}
		

	}

}
