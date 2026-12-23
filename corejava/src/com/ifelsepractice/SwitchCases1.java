package com.ifelsepractice;

import java.util.Scanner;

public class SwitchCases1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Jresey Number :");
		int jerseyNumber = sc.nextInt();

		switch (jerseyNumber) {
		case 3:
			System.out.println("Vibhav Sooryavanshi");
			System.out.println("Super Kid");
			break;

		case 4:
			System.out.println("Abhishek Sharma");
			System.out.println("Aaya Sher");
			break;

		case 45:
			System.out.println("Rohit Sharma");
			System.out.println("Hit-Man");
			break;

		case 18:
			System.out.println("Virat kohli");
			System.out.println("GOAT");
			break;

		default:
			System.out.println("Entered jersey number is not playing in 11 ");

		}

		sc.close();
	}

}
