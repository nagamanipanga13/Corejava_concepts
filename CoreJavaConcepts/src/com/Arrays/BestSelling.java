package com.Arrays;

import java.util.Scanner;

/*2.Write a Java program to calculate the maximum profit from stock prices using an integer array.
Input:
int[] prices = {7, 1, 5, 3, 6, 4};
Output:
Minimum Buying Price: 1
Maximum Selling Price: 6
Maximum Profit: 5
Input:int[] prices = {7, 6, 4, 3, 1};
Output:Maximum Profit: 0*/

public class BestSelling {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int[] arr=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		int minbuy=arr[0];
		int maxsell=0;
		int profit=0;
		int maxpro=0;
		for(int i=1;i<n;i++) {
			if(arr[i]<minbuy) {
				minbuy=arr[i];
			}else {
				profit=arr[i]-minbuy;
				
				if(profit>maxpro) {
					maxpro=profit;
					maxsell=arr[i];
				}
			}
		}
		if(maxpro>0) {
		System.out.println("min buy "+minbuy);
		System.out.println("maxsell "+maxsell);
		System.out.println("max profit "+maxpro);
		}
		

	}

}
