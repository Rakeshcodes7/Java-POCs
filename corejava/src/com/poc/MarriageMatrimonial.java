package com.poc;

import java.util.Scanner;

public class MarriageMatrimonial {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("************************************");
		System.out.println("    Welcome to Rakesh Matrimony");
		System.out.println("************************************");
		
//		profile Registration
		System.out.println("----Profile Registration----");
		
		System.out.print("Enter your Name : ");
		String name = sc.nextLine();
		
		System.out.print("Enter your Age : ");
		int age = sc.nextInt();
		
		System.out.print("Enter your preferred partner gender (Male / Female) :");
		sc.nextLine();
		String gender = sc.nextLine();
		
		System.out.print("Select martial status(Single/Divorced/Widowed) : ");
		String status = sc.nextLine();
		
		String mstatus = "single";
		
		
		System.out.println("==============================");
		System.out.println("     PROFILE INFORMATION");
		System.out.println("==============================");
		
		System.out.println("Candidate Name : "+ name);
		System.out.println("Candidate Age : "+ age);
		System.out.println("Prefferd Gender : "+ gender);
		System.out.println("Martial Status : "+ status);
		System.out.println("Your information has been saved succesfully !!");
		
//		Age Eligibility Verification
		System.out.println("\n----Eligibility Verification----");
		
		if(age>=20 || age<=25) {
			System.out.println( ("\n")+ name +" "+ "your age is Suietable for this match");
		}else {
			System.out.println("Age is not Matching ");
		}
		 
		
//		Martial Eligibility Verification
		if(status.equalsIgnoreCase("single")) {
			 System.out.println(name +" "+ "you are Eligible for Registration ");
		 }else if(status.equalsIgnoreCase("Divorced")) {
			 System.out.println(name + "you are Eligible for Registration "); 
		 } else if(status.equalsIgnoreCase("Widowed")) {
			 System.out.println(name + "you are not Eligible for new Marriage profile "); 
		 }else {
			 System.out.println("Invalid martial Status");
		 }
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
