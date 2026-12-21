package com.constructors;

/// 2. Student – Create a parameterized constructor with student ID, name and marks.
public class Student {

	int sId;
	String name;
	int marks;

	Student(int sId, String name, int marks) {
		this.sId = sId;
		this.name = name;
		this.marks = marks;
	}

	public static void main(String[] args) {
		Student obj1 = new Student(101, "Rakesh", 100);
		Student obj2 = new Student(102, "Rahul", 85);
		Student obj3 = new Student(103, "Kiran", 90);

		System.out.println("Main method Started");
		System.out.println("********************");

		obj1.displayStudentInfo();
		obj2.displayStudentInfo();
		obj3.displayStudentInfo();

		System.out.println("Main method Ended");
	}

	void displayStudentInfo() {
		System.out.println("Student ID : " + sId);
		System.out.println("Student Name : " + name);
		System.out.println("Student Marks : " + marks);
		System.out.println("********************");
	}

}
