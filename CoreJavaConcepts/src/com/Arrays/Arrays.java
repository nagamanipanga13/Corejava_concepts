package com.Arrays;

import java.util.Scanner;

/*1.Write a Java program to count the total nu
mber of digits 2 present in all elements of an array.
INPUT:int[] arr = {23, 45, 32, 223, 4};
OUTPUT:
Digit 2 occurs 4 times
*/
public class Arrays {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int [] arr=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		int c=0;
		for(int i=0;i<n;i++) {
			int temp=arr[i];
			while(temp>0) {
				int r=temp%10;
				if(r==2) {
					c++;
				}
				temp/=10;
			}
		}
		System.out.println("Digit 2 occurs in "+c+" times");

	}

}
