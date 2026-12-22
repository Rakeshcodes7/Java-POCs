package com.ifelsepractice;

import java.util.Scanner;

public class StudentGradingSystem {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your Marks :");
		int marks = sc.nextInt();
		
		if(marks <0 || marks >100){
			System.out.println("Invalid Marks!! pls Try again !!");
		}else if (marks>= 90 && marks <=100) {
			System.out.println("Grade A");	
		}else if (marks>= 80 && marks <=89) {
			System.out.println("Grade b");	
		}else if (marks>= 70 && marks <=79) {
			System.out.println("Grade c");	
		}else if (marks>= 60 && marks <=69) {
			System.out.println("Grade d");	
		}else {
			System.out.println("Fail!!");
		}

		sc.close();
	}

}
