package com.ifelsepractice;

import java.util.Scanner;

public class Practice9 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your Age");
		int age = sc.nextInt();

		if (age >= 18) {
			System.out.println("Congratulation !!");
			System.out.println("You are eligible for Driving Licence");
		} else {
			System.out.println("You are not eligible for Driving Licence");
		}
		sc.close();
	}

}
