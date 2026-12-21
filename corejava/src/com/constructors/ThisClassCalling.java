package com.constructors;

public class ThisClassCalling {

	ThisClassCalling(){

		this(101);
		System.out.println("Default Constructor called");
	}

	ThisClassCalling(int studentId){
		System.out.println("Student ID :"+ studentId);

	}
	public static void main(String[] args) {

		ThisClassCalling obj = new ThisClassCalling();

	}

}
