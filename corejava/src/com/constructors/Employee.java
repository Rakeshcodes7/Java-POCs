package com.constructors;

//4. Employee – Create a constructor with employee ID, name and salary.
// parameterized Constructor
public class Employee {

	int empId;
	String empName;
	double sal;

	Employee(int empId, String empName, double sal) {

		this.empId = empId;
		this.empName = empName;
		this.sal = sal;
	}

	public static void main(String[] args) {

		System.out.println("Main method Started");
		System.out.println("********************");
		Employee obj = new Employee(101, "Rakesh", 50000.00);
		Employee obj1 = new Employee(102, "Ram", 45000.00);
		Employee obj2 = new Employee(103, "Vardhan", 60000.00);

		obj.displayEmployeeInfo();
		obj1.displayEmployeeInfo();
		obj2.displayEmployeeInfo();
		System.out.println("Main method Ended");
	}

	void displayEmployeeInfo() {
	System.out.println("Employee Id : " + empId);
	System.out.println("Employee Name : " + empName);
	System.out.println("Employee Salary : " + sal);
	System.out.println("**************************");
	}
}
