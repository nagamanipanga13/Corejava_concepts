package com.Arrays;

import java.util.Scanner;

/*2.Write a Java program to merge two arrays of different sizes into a third array.*/
public class MergeArray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int arr1[]= {1,2,3};
		int arr2[]= {4,5,6,7};
		int size=arr1.length+arr2.length;
		int arr3[]=new int[size];
		for(int i=0;i<arr1.length;i++) {
			arr3[i]=arr1[i];
		}
		for(int i=0;i<arr2.length;i++) {
			arr3[arr1.length+i]=arr2[i];
		}
		for(int i:arr3) {
			System.out.print(i+" ");
		}

	}

}
