package com.constructors;

public class Employee1 {
	int empId;
	String empName;
	double salary;
	String department;

	Employee1() {
		this("Rakesh");
	}

	Employee1(String empName) {
		this(empName, 85000.00);
	}

	Employee1(String empName, double salary) {
		this(101, empName, salary);
	}

	Employee1(int empId, String empName, double salary) {
		this(empId, empName, salary, "Development");
	}

	Employee1(int empId, String empName, double salary, String department) {
		this.empId = empId;
		this.empName = empName;
		this.salary = salary;
		this.department = department;
	}

	public static void main(String[] args) {
		System.out.println("Main Method Started");
		System.out.println("********************");
		System.out.println("Employee Information:");
		Employee1 e1 = new Employee1();
		Employee1 e2 = new Employee1("Rakesh");
		Employee1 e3 = new Employee1("Rakesh", 75000.00);
		Employee1 e4 = new Employee1(102, "Rakesh", 95000.00, "Testing");

		e1.displayEmployeeInfo();
		System.out.println("************************");
		e2.displayEmployeeInfo();
		System.out.println("************************");
		e3.displayEmployeeInfo();
		System.out.println("************************");
		e4.displayEmployeeInfo();
		System.out.println("************************");
		System.out.println("Main Method Ended");

	}

	void displayEmployeeInfo() {
		System.out.println("Employee ID : " + empId);
		System.out.println("Employee Name : " + empName);
		System.out.println("Salary : " + salary);
		System.out.println("Department Name : " + department);
	}
}
