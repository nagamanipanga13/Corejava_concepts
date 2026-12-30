package com.logicalstatements;

import java.util.Scanner;

/*3.Write a Java program to check whether a given number is a Magic Number or not
input:145
output:magic number
magic number:A Magic Number is a number in which we repeatedly calculate the sum of its digits until
 we get a single digit. 
If the final single digit is 1, then it is called a Magic Number.*/

public class MagicNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int n=sc.nextInt();
		if(isMagic(n)) {
			System.out.println("Given number is magic number");
		}else {
			System.out.println("Given is not a magic number");
		}

	}
	static boolean isMagic(int n) {
	    int sum = 0;
	    while (n > 0 || sum > 9) {
	        if (n == 0) {
	            n = sum;
	            sum = 0;
	        } else {
	            sum += n % 10;
	            n /= 10;
	        }
	    }

	    return sum == 1;
	}
	/*static boolean isMagic(int n) {
	    int r = 0;
	    int sum ;

	    while(n >= 10) {
	        sum = 0;

	        while(n > 0) {
	            int r2 = n % 10;
	            n /= 10;
	            sum += r2;
	        }

	        n = sum;
	    }

	    return n == 1;
	}*/

}
