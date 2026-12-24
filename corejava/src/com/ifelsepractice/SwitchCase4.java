package com.ifelsepractice;

import java.util.Scanner;

public class SwitchCase4 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String yn = "";
		
		do {
		System.out.println("Enter any Number 1 to 7 :");
		int number = sc.nextInt();

		switch (number) {
		case 1:
			System.out.println("Sunday");
			break;
		case 2:
			System.out.println("Monday");
			break;
		case 3:
			System.out.println("Tuesday");
			break;
		case 4:
			System.out.println("Wednesday");
			break;
		case 5:
			System.out.println("Thursday");
			break;
		case 6:
			System.out.println("Friday");
			return;
		case 7:
			System.out.println("Saturday");
			break;
		default:
			System.out.println("Invalid Number Entry!! pls try again");
			sc.close();
          		}
		
		System.out.println("Do you want to Continue..?");
		System.out.println("Enter Y for Yes N for No");
		yn= sc.next();
         	}while (yn.equalsIgnoreCase("y"));
		System.out.println("Exit");
	
		
	}
}
