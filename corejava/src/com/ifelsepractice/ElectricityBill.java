package com.ifelsepractice;

import java.util.Scanner;

public class ElectricityBill {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter electricity Units consumed : ");
		int units = sc.nextInt();
		
		double bill;

		if (units <= 50) {
			bill = units * 0.50;
			System.out.println("Your electricity bill Rs : "+ bill);
		} 
		
		else if (units >= 51 && units <=150) {
			bill  = units * 0.75;
			System.out.println("Your electricity bill Rs : "+ bill);
		}
		
		else if (units >= 151 && units <=200) {
			bill = units * 1.20;
	                 
			System.out.println("Your electricity bill Rs : "+ bill);
		}
		
		else {
			bill = units * 1.50;
        	System.out.println("Your electricity bill Rs : "+ bill);
        	
        	sc.close();
		}
	}

}
