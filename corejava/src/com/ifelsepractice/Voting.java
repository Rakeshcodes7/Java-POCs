package com.ifelsepractice;

import java.util.Scanner;

///Take a person's age as input. Print if they are eligible to vote (18+). 
/// If they are 60 or older, also print that they qualify for senior citizen benefits.

public class Voting {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your Age Here :");
		int age = sc.nextInt();
		
		if(age >=18 && age<=59 ){
			System.out.println("Congratulations!! you are Eligible to Vote!!");
		}else if(age>=60) {
			System.out.println("Congratulations!! you are qualify for senior citizen benefits");
		}else if (age >= 0 && age <18) {
			System.out.println("you are NOT Eligible to Vote!!");
			
		}
		sc.close();
	}

}
