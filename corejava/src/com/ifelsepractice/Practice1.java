package com.ifelsepractice;


import java.util.Scanner;

public class Practice1 {


		 public static void main(String[] args) {

		     Scanner sc = new Scanner(System.in);

		     System.out.print("Enter a number: ");
		     int value = sc.nextInt();

		     if (value > 0) {
		         System.out.println("Positive Number");
		     }
		     else if (value < 0) {
		         System.out.println("Negative Number");
		     }
		     else {
		         System.out.println("Zero");
		     }

		     sc.close();
		 }

}