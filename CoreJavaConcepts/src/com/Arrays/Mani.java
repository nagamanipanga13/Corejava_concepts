package com.Arrays;

import java.util.Scanner;

/*Java:
1.Write a Java program to accept a \(4 \times 4\) matrix of sequential integers from 1 to 16, reverse the elements of each row, and transform specific elements according to the pattern shown in the sample output (e.g., squaring certain diagonal or boundary values).
Input:
[ 1   2   3   4 ]
[ 5   6   7   8 ]
[ 9  10  11  12 ]
[ 13 14  15  16 ]
Output:
[ 16   3   2   1 ]
[ 10  36  14  16 ]
[ 12  11 100   9 ]
[ 26  28  30 256 ]*/

public class Mani {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[][] arr = new int[n][n];
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				arr[i][j] = sc.nextInt();
			}
		}
		for (int i = 0; i < arr.length; i++) {
			if (i % 2 == 0) {
				for (int j = arr[i].length - 1; j >= 0; j--) {
					if (i == (n - 1 - j)) {   // It means checks diagonal after reversing the row
						System.out.print(arr[i][j] * arr[i][j] + " ");
					} else {
						System.out.print(arr[i][j] + " ");
					}
				}

				System.out.println();
			} else {
				for (int j = 0; j < arr.length; j++) {
					if (!(i == j)) {
						System.out.print(arr[i][j] * 2 + " ");
					} else if (i == j) {
						System.out.print(arr[i][j] * arr[i][j] + " ");
					} else
						System.out.print(arr[i][j] + " ");
				}
				System.out.println();
			}

		}

	}

}
