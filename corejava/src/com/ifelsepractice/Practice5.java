package com.ifelsepractice;

import java.util.Scanner;

///Check whether a number is zero or non-zero
public class Practice5 {

	public static void main(String[] args) {
		System.out.println("Enyter your Number");
		Scanner sc=new Scanner(System.in);
		int Number = sc.nextInt();
		
		if(Number > 0 ) {
			System.out.println("Positive Number");
		}
		else if (Number < 0 ){
			System.out.println("Negative Number");
		}
		else {
			System.out.println("Zero");		}
		
	
	
	}

}
