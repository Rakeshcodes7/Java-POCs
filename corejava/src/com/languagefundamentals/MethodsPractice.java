package com.languagefundamentals;

import java.util.Scanner;

public class MethodsPractice {
	Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		MethodsPractice obj = new MethodsPractice();
		System.out.println("********Student Information********");
		System.out.println("Main method started");

		String name = obj.name();
		int age = obj.age();
		String clgName = obj.clgName();
		String address = obj.address();
		String Qualification = obj. Qualification();
//		double addTwoNumbers = obj.addTwoNumbers();


		String Student_Info = name  +  age + clgName + address + Qualification;

		System.out.println("Main method ended");
	}

//   1.  Create a method to print your name.
	String name() {
		System.out.println("Enter your Name:");
		String name = sc.nextLine();
		return name;
	}

//	 2. Display your age using a method.
	int age() {
		System.out.println("Enter your age :");
		int age = sc.nextInt();
		return age;
	}

//   3.Create a method to print your college name.
	String clgName() {
		System.out.println("Enter your clg name :");
		String clgName = sc.nextLine();
		sc.nextLine();
		return clgName;
	}
//    4. Display your address using a method.
	String address () {
		System.out.println("Enter your address: ");
		String address = sc.nextLine();
		return address;
	}
//	 5.Display your qualification using a method.
	String Qualification () {
		System.out.println(" Enter your Qualification :");
	String Qualification = sc.nextLine();
	return Qualification;
	}


	}








