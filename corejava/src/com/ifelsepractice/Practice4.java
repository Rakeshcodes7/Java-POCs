package com.ifelsepractice;
/////Check whether a number is divisible by 5
/// 
import java.util.Scanner;

public class Practice4 {

	public static void main(String[] args) {
		System.out.println("Enter Number Here :");
		Scanner sc=new Scanner(System.in);
		int Number = sc.nextInt();
		
		if(Number % 5 == 0) {
			System.out.println("Possible");
		}else {
			System.out.println("Not Possible");
		}
		

	}

}
