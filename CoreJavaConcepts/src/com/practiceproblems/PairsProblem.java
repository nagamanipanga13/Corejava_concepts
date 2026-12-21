package com.practiceproblems;
/*Java Programming Question – Pair Comparison
Given a 2D array of integer pairs, where each pair represents a range [start, end].

For each range, check whether any of the other ranges fits completely inside it.

A range [x, y] fits inside [a, b] if:
- a <= x
- y <= b
Print 1 if at least one of the other ranges fits inside the current range. Otherwise, print 0.*/
import java.util.Scanner;

public class PairsProblem {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int row=sc.nextInt();
		int col=sc.nextInt();
		int[][] arr=new int[row][col];
		for(int i=0;i<row;i++) {
			for(int j=0;j<col;j++) {
				arr[i][j]=sc.nextInt();
			}
		}
		for(int i=0;i<arr.length;i++) {
			boolean status=false;
			int start=arr[i][0];
			int end=arr[i][col-1];
			for(int j=0;j<arr.length;j++) {
				if(i!=j && start<=arr[j][0] && end>=arr[j][col-1]) {
					status=true;
					break;
				}
			}
			if(status) {
				System.out.print("1 ");
			}else System.out.print("0 ");
		}

	}

}
