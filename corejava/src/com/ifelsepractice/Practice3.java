package com.ifelsepractice;

import java.util.Scanner;

/// Check whether a person is eligible to vote (age 18 or above).
/// 
public class Practice3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your Age");
		int age = sc.nextInt();

		if (age >= 18) {
			System.out.println("Congratulation !!");
			System.out.println("You are eligible for voting");
		} else {
			System.out.println("You are not eligible for voting");
		}


	}
}
