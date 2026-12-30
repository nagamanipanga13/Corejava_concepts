package com.Arrays;

import java.util.Scanner;

//3.Write a Java program to count even and odd numbers in an array.
public class CountEvenOdd {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int[] arr=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		int even=0;
		int odd=0;
		for(int i=0;i<n;i++) {
			if(arr[i]%2==0) {
				even++;
			}else odd++;
		}
		System.out.println("Count of even numbers:"+even);
		System.out.println("Count of odd numbers:"+odd);
		

	}

}
