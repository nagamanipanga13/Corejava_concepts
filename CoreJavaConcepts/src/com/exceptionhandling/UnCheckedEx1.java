package com.exceptionhandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class UnCheckedEx1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=0;
		int b=0;
		try {
			a=sc.nextInt();
		    b=sc.nextInt();
		}catch(InputMismatchException  ie) {    // this will excute .
	                                            // excute order ---> child --- parent
			System.err.print(ie.toString());    // parent----child---->it gives error
			
		}catch(Exception ie) {
			ie.printStackTrace();
			System.err.print(ie.toString());
			
		}
		
		try {
			System.out.println(a/b);
			System.out.println("hello !!!!!");
			
		}catch(ArithmeticException e) {
			e.printStackTrace();
			System.out.println(e.getMessage());
			System.out.println(e.toString());
			
		}
		System.out.println("Java Full Stack");
		System.out.println("method ended ");

	}

}
