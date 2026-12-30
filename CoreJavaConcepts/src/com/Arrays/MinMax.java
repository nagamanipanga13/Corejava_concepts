package com.Arrays;

import java.util.Scanner;

public class MinMax {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int[] ar=new int[n];
		for(int i=0;i<n;i++) {
			ar[i]=sc.nextInt();
		}
		maxMinNumber(ar);
	}
	static void maxMinNumber(int ar[]) {
		int min=ar[0];
		int max=ar[0];
		for(int i=0;i<ar.length;i++) {
			if(ar[i]<min) {
				min=ar[i];
			}else if(ar[i]>max) {
				max=ar[i];
			}
			
		}
		System.out.println("Max Element:"+max);
		System.out.println("Min Element:"+min);	
	}

}
