package com.constructors;

public class Employee2 {

	int empId;
	String empName;
	String department;
	double salary;

	Employee2(int empId, String empName){
		this(empId,empName,"IT", 25000.00);
	}

	Employee2(int empId, String empName, String department, double salary){
		this.empId=empId;
		this.empName=empName;
		this.department=department;
		this.salary=salary;
	}
	public static void main(String[] args) {

		System.out.println("Main method Started");

		Employee2 obj1 = new Employee2(101,"Rakesh");
		Employee2 obj2 = new Employee2(102, "Vardhan","IT",50000.00);

	 obj1.showEmployeeInfo();
	 obj2.showEmployeeInfo();
	 System.out.println("Main method Ended");

	}

	void showEmployeeInfo() {

	System.out.println("Employee Id : "+ empId );
	System.out.println("Employee Name : "+ empName );
	System.out.println("Employee Department : "+ department );
	System.out.println("Employee Salary : "+ salary );
	System.out.println("************************");

	}
}
