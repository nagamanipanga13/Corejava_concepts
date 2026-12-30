package com.logicalstatements;
import java.util.*;
/**JAVA*:

1.Write a Java program to calculate the electricity bill based on the type of customer using a switch statement.

Requirements:
1. Accept the customer type from the user.
2. Accept the number of electricity units consumed.
3. Calculate the bill based on the customer type.
4. Display the customer type, consumed units and total bill amount.
5. 
Electricity Bill: Accept the type of customer (Domestic, Commercial, Industrial) and calculate the bill based on different rates.

Electricity Charges:
Customer Type	Rate per Unit
Domestic	₹5
Commercial	₹8
Industrial	₹10*/
public class ElectricityBill {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Customer Type :");
		String type=sc.next().toLowerCase();
		System.out.println("Enter no of units :");
		int units=sc.nextInt();
		double totalBill=0;
		switch(type) {
		case "domestic"->{
			totalBill=units*5;
			
		}
		case "commercial" ->{
			totalBill=units*8;
			
		}
		case "industrial" ->{
			totalBill=units*8;
			
		}
		default ->System.out.println("Entered customer type is not valid");
		
		}
		
		System.out.println("Customer Type is :"+type);
		System.out.println("No of units :"+units);
		System.out.println("Total Electricit Bill :"+totalBill);

	}

}
