package com.Arrays;

import java.util.Arrays;
import java.util.Scanner;

/*Java:
1.Given an integer array and an integer K, rotate the array to the right by K positions. 
Each element shifted beyond the last index should move to the beginning of the array.
Input:
Array: [1, 2, 3, 4, 5]
K = 2

Output:[4, 5, 1, 2, 3]*/

public class KthRotation {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int[] arr=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		int k=sc.nextInt();
		/***********************
		k = k%n;     // 2%5=2
		/*System.out.println(".........Normal printing..................");
		for(int i=n-k;i<n;i++) {  //3
			System.out.print(arr[i]+" ");
		}
		for(int i=0;i<n-k;i++) {  // i<=2
			System.out.print(arr[i]+" ");
		}
		**************  changing indexes also  *******************/
		
		k=k%n;
		reverse(arr,0,n-1);
		reverse(arr,0,k-1);
		reverse(arr,k,n-1);
		System.out.println(Arrays.toString(arr));

	}
	static void reverse(int[] arr,int start,int end) {
		
		while(start<end) {                    //5 4 3 2 1
			int temp=arr[start];
			arr[start]=arr[end];
			arr[end]=temp;
			start++;
			end--;
		}
	}

}
