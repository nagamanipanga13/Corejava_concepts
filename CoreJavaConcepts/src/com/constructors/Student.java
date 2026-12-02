package com.constructors;
/*Create a Java program using a Students class.
Requirements:
1. Create three instance variables:
   - sid – int
   - sname – String
   - marks – double
2. Create three overloaded constructors:
   - No-argument constructor: Initialize default values (101, "Unknown", 0.0).
   - One-parameter constructor: Accept sid and initialize it.
   - Three-parameter constructor: Accept sid, sname, and marks.
3. Create a display() method to print student details.
4. Create three objects using all three constructors.

******************************************************

public class Student {
	int sid;
	String sname;
	double marks;
	Student(int sid,String sname,double marks){
		this.sid=sid;
		this.sname=sname;
		this.marks=marks;
	}
	Student(int sid){
		this.sid=sid;
	}
	Student(){
		sid=101;
		sname="unknown";
		marks=0.0;
		
	}
	public static void main(String[] args) {
		
		Student s1=new Student();
		Student s2=new Student(102);
		Student s3=new Student(102,"mani",50);
		System.out.println("Student 1 Details:");
		s1.display();
		System.out.println("Student 2 Details:");
		s2.display();
		System.out.println("Student 3 Details:");
		s3.display();

	}
	void display() {
		System.out.println("Student id :"+sid);
		System.out.println("Student Name:"+sname);
		System.out.println("Studnet marks :"+marks);
	}

}
************************
*Question 2 – Constructor Chaining using this()
Create a Students class with:
- int sid
- String sname
- double marks
Create three constructors:
1. No-argument constructor should call the one-parameter constructor using this(101).
2. One-parameter constructor should call the two-parameter constructor using this(sid, "Mani").
3. Two-parameter constructor should initialize all three variables. Set marks = 85.5.
Create an object using the no-argument constructor and display all details.
***************************************
public class Student{
	int sid;
	String sname;
	double marks;
	Student(){
		this(101);
		System.out.println("no-arg constructor called");
	}
	Student(int sid){
		this(sid,"mani");
		System.out.println("one arg constructor called");
	}
	Student(int sid,String sname){
		this.sid=sid;
		this.sname=sname;
		marks=85.5;
	}
	public static void main(String args[]) {
		Student s=new Student();
		s.display();
		
	}
	void display() {
		System.out.println("Student id :"+sid);
		System.out.println("Student Name:"+sname);
		System.out.println("Studnet marks :"+marks);
	}
}
********************************************************
*Question 3 – Copy Constructor
Create a Student class with the following variables:
int sid;
String sname;
double marks;
Requirements:
1. Create a parameterized constructor to initialize all three variables.
2. Create a copy constructor that accepts another Student object and copies its values.
3. In main():
   - Create object s1 with your own values.
   - Create object s2 by copying s1.
   - Change only s2.sname to "Chetan".
   - Display both objects.
   *********************************************************
public class Student{
	int sid;
	String sname;
	double marks;
	Student(int sid,String sname,double marks){
		this.sid=sid;
		this.sname=sname;
		this.marks=marks;
	}
	Student(Student s){
		this.sid=s.sid;
		this.sname=s.sname;
		//this.sname="chetan";// 2nd
		//sname="rupa"; //3rd
		this.marks=s.marks;
	}
	public static void main(String args[]) {
		Student s1=new Student(101,"mani",100);
		Student s2=new Student(s1);//(s1,"chetan");this also correct but we have to pass arg to constructor Student(Student s,String sname)like
		s1.display();
		s2.sname="Nari"; // one way after copying then we change   best this 
		s2.display();
	}
	void display() {
		System.out.println("Student id :"+sid);
		System.out.println("Student Name:"+sname);
		System.out.println("Studnet marks :"+marks);
	}
}
**********************************************************
Question 4 – Constructor Chaining using super()
Easy–Medium
Create two classes: Person and Student.
Requirements:
1. Parent class – Person
- Create instance variables:
  - name – String
  - age – int
- Create a parameterized constructor to initialize both variables.
- Print "Parent constructor called".
2. Child class – Student
- Use extends Person.
- Create an instance variable sid – int.
- Create a parameterized constructor with sid, name, and age.
- Use super() to initialize the parent class variables.
- Print "Child constructor called".
3. Main method
- Create one Student object with your own values.
- Create a display() method to print all details. 
********************
 class Person{
	int age;
	String name;
	Person(int age,String name){
		this.age=age;
		this.name=name;
		System.out.println("parent constructor called");
	}
}
public class Student extends Person{
	int sid;
	Student(int sid,String name,int age){
		super(age,name);
		this.sid=sid;
		System.out.println("Child construor called");
	}
	void display() {
		System.out.println("Student id :"+sid);
		System.out.println("Student Name:"+name);
		System.out.println("Studnet age :"+age);
	}
	public static void main(String args[]) {
		Student s=new Student(101,"mani",21);
		s.display();
	}
}
************************
Question 5 – Accessing Parent Variables using super
Easy–Medium
Create two classes: Employee and Developer.
Requirements:
1. Parent class – Employee
- Create instance variables:
  - name – String
  - salary – double
- Initialize them with a parameterized constructor.
2. Child class – Developer
- Extend Employee.
- Create two instance variables:
  - name – String
  - salary – double
- Initialize child variables using a parameterized constructor.
- Use super() to call the parent constructor.
3. Create a display method:
Print both parent and child variables using:
- super.name
- super.salary
- this.name
- this.salary
4. Main method:
Create one Developer object with these values:
- Parent name: "Mani"
- Parent salary: 30000
- Developer name: "Chetan"
- Developer salary: 50000 
***************************
class Employee{
	String name;
	double sal;
	Employee(String name,double sal){
		this.name=name;
		this.sal=sal;
	}
}
public class Student extends Employee{
	String name;
	double sal;
	Student(String pname,double psal,String name,double sal){
		super(pname,psal);
		this.name=name;
		this.sal=sal;
	}
	public static void main(String args[]) {
		Student s=new Student("mani",30000,"chetan",50000);
		s.display();
	}
	void display() {
		System.out.println("Student details:");
		System.out.println("Student name:"+this.name);
		System.out.println("Student sal:"+this.sal);
		System.out.println("person details:");
		System.out.println("person name:"+super.name);
		System.out.println("person sal:"+super.sal);
		
	}
}
********************
*Question 6 – Calling Parent Class Method using super.method()
Medium
Create two classes: Employee and Developer.
Requirements:
1. Parent class – Employee
- Create a method display() that prints "This is Employee class method".
- Create another method work() that prints "Employee is working".
2. Child class – Developer
- Extend Employee.
- Override the display() method and print "This is Developer class method".
- Inside the child class display() method, call the parent class display() using super.display().
- Create a separate method show() and call the parent class work() using super.work().
3. Main method
- Create one Developer object.
- Call display() and show().*/
class Emploes{
	void display(){
		System.out.println("This is Employee class method");
	}
	void work() {
		System.out.println("Employee is working");
	}
}
public class Student extends Emploes{
	void display() {
		super.display();
		System.out.println("This is Student class method");
	}
	void show() {
		super.work();
		
	}
	public static void main(String args[]) {
		Student s=new Student();
		s.display();
		s.show();
	}
}












