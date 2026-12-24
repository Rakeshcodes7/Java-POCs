package com.ifelsepractice;

import java.util.Scanner;

public class SwitchCase3 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		String yn = "";
		do {
			System.out.println("Enter any Numbers like (1 2 --- 12):");
			
			int sym = sc.nextInt();

			switch (sym) {
			case 1 -> System.out.println("January");
			case 2 -> System.out.println("February");
			case 3 -> System.out.println("March");
			case 4 -> System.out.println("April");
			case 5 -> System.out.println("May");
			case 6 -> System.out.println("June");
			case 7 -> System.out.println("July");
			case 8 -> System.out.println("August");
			case 9 -> System.out.println("September");
			case 10 -> System.out.println("October");
			case 11 -> System.out.println("November");
			case 12 -> System.out.println("December");
			default -> System.out.println("Invalid Number ");
			}
			System.out.println("Do you want to continue ..?");
			System.out.println(" Click Y for yes N for No ");
			yn = sc.next();

		} while (yn.equalsIgnoreCase("y"));
		System.out.println("Left trun icchuko Exit Untadhi");
		sc.close();
	}
}
