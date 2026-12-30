package com.Arrays;
/*2.Write a program to count the frequency of every element in an array.
Input:  1 2 2 3 1 2
Output:
1 -> 2
2 -> 3
3 -> 1*/
import java.util.Scanner;

public class FrequencyCount {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int[] arr=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		boolean vis[]=new boolean[n];
		for(int i=0;i<n;i++) {
			int count=1;
			if(vis[i]==true) {
				continue;
			}
			for(int j=i+1;j<n;j++) {
				if(arr[i]==arr[j]) {
					count++;
				}
				vis[j]=true;
			}

			System.out.println(arr[i]+"--->"+count);
			
		}

	}

}
