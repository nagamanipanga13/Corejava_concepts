package com.Arrays;

import java.util.Scanner;
import java.util.Arrays;

/* example Input:  {2, 3, 4, 5}
Output: {60, 40, 30, 24} */

public class ProductOfArrayExceptItself {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int[] arr=new int[n];
		int[] res=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		
		// TC:O(n)  SC:O(n)
		int left=1;
		for(int i=0;i<n;i++) {
			res[i]=left;
			left*=arr[i];
		}
		int right=1;
		for(int i=n-1;i>=0;i--) {
			res[i]=res[i]*right;
			right*=arr[i];
		}
		
		/*  TC: O(n^2)
		for(int i=0;i<n;i++) {
			int pro=1;
			for(int j=0;j<n;j++) {
				if(i!=j) {
					pro*=arr[j];
				}
			}
			res[i]=pro;
		}
		*/
		
		/*for(int i:res) {
			System.out.print(i+" ");
		}*/
		System.out.println(Arrays.toString(res));
		

	}

}
