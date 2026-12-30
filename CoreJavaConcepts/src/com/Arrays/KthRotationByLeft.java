package com.Arrays;

/*1.Rotate an array to the left by K positions.
Input:
int[] arr = {10, 20, 30, 40, 50};
int k = 2;
Output:
30 40 50 10 20
*/

import java.util.Arrays;
import java.util.Scanner;

public class KthRotationByLeft {

	public static void main(String[] args) {
		
			Scanner sc=new Scanner(System.in);
			int n=sc.nextInt();
			int[] arr=new int[n];
			for(int i=0;i<n;i++) {
				arr[i]=sc.nextInt();
			}
			int k=sc.nextInt();
			k=k%n;
			
			reverse(arr,0,k-1);
			reverse(arr,k,n-1);
			reverse(arr,0,n-1);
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
