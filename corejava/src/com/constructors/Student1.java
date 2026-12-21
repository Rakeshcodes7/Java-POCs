package com.constructors;
/// No-Argument Constructor
public class Student1 {
	int id;
	String name;
	int age;
	Student1(){
		id = 100;
		name="Rakesh";
		age= 23;
	}
	public static void main(String[] args) {
		Student1  obj = new Student1();

		System.out.println("Student id :" +obj.id);
		System.out.println("Student Name :"+obj.name);
		System.out.println("Student age :"+obj.age);

	}

}
