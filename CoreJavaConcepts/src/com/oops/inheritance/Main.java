package com.oops.inheritance;
/*Java:
1.create a clas Product using fields 
productId
productName
price
1. Create a child class Electronics that inherits the Product class and contains:
brand
warranty
1. Create another child class Mobile that inherits the Electronics class and contains:
ram
storage
Requirements:
1.Initialize all instance variables using parameterized constructors.
2.Use super() to call the parent class constructors.
3.Create a method displayDetails() in the parent class.
4.Override the displayDetails() method in the child classes.
5.Create an object of the Mobile class and display all product details, including product, electronics, and mobile details.*/


class Product{
	int pid;
	String pname;
	double price;
	Product(int pid,String pname,double price){
		this.pid=pid;
		this.pname=pname;
		this.price=price;
	}
	void display() {
		System.out.println("Product Details: ");
		System.out.println("Product Id --> "+pid);
		System.out.println("Product Name -->"+pname);
		System.out.println("Product Price -->"+price);
	}
}
class Electronics extends Product{
	String brand;
	int warranty;
	Electronics(int pid,String pname,double price,String brand,int warranty){
		super(pid,pname,price);
		this.brand=brand;
		this.warranty=warranty;
	}
	@Override
	void display() {
		super.display();
		System.out.println("brand name --> "+brand);
		System.out.println("warranty -->"+warranty+" months");
	}
	
}
class Mobile extends Electronics{
	int ram;
	int storage;
	Mobile(int pid,String pname,double price,String brand,int warranty,int ram,int storage){
		super(pid,pname,price,brand,warranty);
		this.ram=ram;
		this.storage=storage;
	}
	@Override
	void display() {
		super.display();
		System.out.println("ram quantity--> "+ram +" gb");
		System.out.println("Storage --> "+storage +" gb");
	}
}
public class Main {

	public static void main(String[] args) {
		Mobile m=new Mobile(13,"Realme",450000.00,"realme",6,8,250);
		m.display();
		

	}

}
