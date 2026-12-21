package com.ifelsepractice;

import java.util.Scanner;

///Check whether a student passed or failed (passing marks: 35).
public class Practice6 {

	public static void main(String[] args) {
		System.out.println("Enter Marks Here :");
		Scanner sc=new Scanner(System.in);
		int Marks = sc.nextInt();
		
		if(Marks >= 35) {
			System.out.println("Congartutlations!! you are passed!! :");
		}else {
			System.out.println("Failed!! :");
			
		}

	}

}
