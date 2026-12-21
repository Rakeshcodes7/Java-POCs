package com.constructors;

public class StudentReport1 {

	String name;
	int rollNumber;
	int subject1;
	int subject2;
	int subject3;

	StudentReport1(String name, int rollNumber, int subject1, int subject2, int subject3){
		this.name = name;
		this.rollNumber = rollNumber;
		this.subject1 = subject1;
		this.subject2 = subject2;
		this.subject3 = subject3;
	}

	// Method to calculate total marks
	 int  calculateTotal(){
		return (subject1 + subject2 + subject3);
	}

	// Method to calculate percentage
	 double calculatePercentage() {
		 return calculateTotal()/3.0;

	 }

	public static void main(String[] args) {

		System.out.println("Student Information :");
		System.out.println("*************************");

		StudentReport1 s1 = new StudentReport1("Rakesh", 101, 90, 92, 86);
		StudentReport1 s2 = new StudentReport1("Vijay", 102, 99, 87, 80);

		s1.dispalyStudentInfo();
		System.out.println("*************************");
		s2.dispalyStudentInfo();
	}
void dispalyStudentInfo(){
	System.out.println("Student Name : "+ name);
	System.out.println("Student Roll Number : "+ rollNumber);
	System.out.println("Subject1 Marks : "+ subject1);
	System.out.println("Subject2 Marks : "+ subject2);
	System.out.println("Subject3 Marks : "+ subject3);

	 System.out.println("Total Marks: " + calculateTotal());
     System.out.println("Percentage: " + calculatePercentage() + "%");

}
}




















