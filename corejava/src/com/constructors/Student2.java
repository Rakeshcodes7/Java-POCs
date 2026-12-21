package com.constructors;

// Copy Constructors
public class Student2 {

	int id;
	String name;

//	Parameterized constructor
	Student2 (int id, String name){
		this.id = id;
		this.name = name;
	}
//	Copy constructor
	Student2 (Student2 s){
		this.id = s.id;
		this.name = s.name;
	}

	public static void main(String[] args) {

	System.out.println("Main Method Started");
	System.out.println("**********************");

	Student2 s1 = new Student2(1001, "Rakesh");
	Student2 s2 = new Student2(s1);

	System.out.println(s1.id+" "+s1.name );
	System.out.println(s2.id+" "+s2.name );
	System.out.println("**********************");
	System.out.println("Main Method Ended");
	}


}
