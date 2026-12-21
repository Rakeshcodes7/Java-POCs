package com.ifelsepractice;

/// Check whether a number is a two-digit number. code
import java.util.Scanner;

public class Practice8 {

	public static void main(String[] args) {
		System.out.println("Enter Number Here :");
		Scanner sc = new Scanner(System.in);
		int Number = sc.nextInt();

		if (Number >= 10 && Number <= 99) {
			System.out.println("Two Digit Number");
		} else {
			System.out.println("Not a two digit Number");
		}
		sc.close();
	}

}
