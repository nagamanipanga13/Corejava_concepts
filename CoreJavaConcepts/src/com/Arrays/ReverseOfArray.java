package com.Arrays;
import java.util.Arrays;
import java.util.Scanner;
public class ReverseOfArray {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int [] arr=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		reverseArray(arr);
	}
	static void reverseArray(int[] arr) {
		System.out.println("Reverse of an array");
		/*using for loop
		for(int i=arr.length-1;i>=0;i--) {
			System.out.println(arr[i]+" ");
		}*/
		//using two pointers
		int start=0;
		int end=arr.length-1;
		while(start<end) {
			int temp=arr[start];
			arr[start]=arr[end];
			arr[end]=temp;
			start++;
			end--;
		}
		System.out.println(Arrays.toString(arr));
	}

}
