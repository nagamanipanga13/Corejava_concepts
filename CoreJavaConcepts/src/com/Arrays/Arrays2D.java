package com.Arrays;
/*1.Write a Java program to declare and initialize a 2D array with 3 rows and 3 columns. Print all the elements of the array in matrix format using nested for loops.
3.Write a Java program to find the sum of all elements in an array.
Input:[1,2,3,4]
Output:10
4.Write a Java program to reverse an array elements
Input:[23,45,67]
Output:[32,54,76]*/
public class Arrays2D {

	public static void main(String[] args) {
		int [][] arr=new int[3][3];
		arr[0][0]=10;
		arr[0][1]=11;
		arr[0][2]=13;
		arr[1][0]=10;
		arr[1][1]=11;
		arr[1][2]=13;
		arr[2][0]=10;
		arr[2][1]=11;
		arr[2][2]=13;
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		

	}

}
