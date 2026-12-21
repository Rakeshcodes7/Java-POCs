package com.ifelsepractice;

import java.util.Scanner;

/// Check whether a number is even or odd.

public class Practice2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number:");
		int Number = sc.nextInt();

		if (Number % 2 == 0) {
			System.out.println("Even Number");
		} else {
			System.out.println("Odd Number");
		}
		sc.close();
	}

}
