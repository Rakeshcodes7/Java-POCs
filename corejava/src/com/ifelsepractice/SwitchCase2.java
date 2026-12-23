package com.ifelsepractice;

import java.util.Scanner;

public class SwitchCase2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter status code for more Info : ");
		int statusCode = sc.nextInt();

		switch (statusCode) {
		case 200 -> {
			System.out.println("OK");
			System.out.println("Request completed successfully.");
		}

		case 201 -> System.out.println("Created");
		case 202 -> System.out.println("Accepeted");
		case 204 -> System.out.println("NO Content");

		case 400 -> System.out.println("Bad Request");
		case 401 -> System.out.println("Unauthorized");
		case 403 -> System.out.println("Forbidden");
		case 404 -> System.out.println("Not Found");
		case 405 -> System.out.println("Method Not Allowed");

		case 500 -> System.out.println("Internal Server Error");

		default -> System.out.println("Invalid Status code in my app");

		}
	}

}
