
package com.constructors;

class Employee {

    int empid;
    String name;
    String department;
    double sal;
    
    Employee() {
        this(101, "Chetan", "Manager", 1500000);
    }

 
    Employee(int empid, String name, String department, double sal) {
        this.empid = empid;
        this.name = name;
        this.department = department;
        this.sal = sal;
    }

    void displayDetails() {
        System.out.println("Employee ID: " + empid);
        System.out.println("Employee Name: " + name);
        System.out.println("Employee Department: " + department);
        System.out.println("Employee Salary: " + sal);
    }
}

class PermanentEmployee extends Employee {

    PermanentEmployee() {
        super();
    }

	// optional this
	/*
	 * PermanentEmployee(int empid, String name, String department, double sal) {
	 * super(empid, name, department, sal); }
	 */
	 
}

public class ContractEmployee extends Employee {

    int duration;

    ContractEmployee(int empid, String name, String department,
                     double sal, int duration) {

        super(empid, name, department, sal);
        this.duration = duration;
    }

    void displayDetails() {
        super.displayDetails();
        System.out.println("Contract Duration: " + duration + " months");
    }

    public static void main(String[] args) {

        PermanentEmployee p = new PermanentEmployee();

        System.out.println("PERMANENT EMPLOYEE DETAILS");
        p.displayDetails();

        System.out.println("***************************");

        ContractEmployee c = new ContractEmployee(
            102, "Mani", "Software Developer", 600000, 6
        );

        System.out.println("CONTRACT EMPLOYEE DETAILS");
        c.displayDetails();
    }
}
