package com.ifelsepractice;

import java.util.Scanner;

public class TestElseIf2 {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Welcome to SBI ATM :");
		int pin = sc.nextInt();

		if (pin == 2020) {
			System.out.println("PIN Verified Succesfully");
		}
     
	}

}
