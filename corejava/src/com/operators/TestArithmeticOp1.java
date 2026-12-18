package com.operators;

/// Arithmetic operators ==> + - *  / %
public class TestArithmeticOp1 {

	public static void main(String[] args) {

		int a = 10;
		int b = 5;
		
		int c = 99;
		int d = 8;

		System.out.println("Addition of two numbers : " + a + b); // 105
//		BODMAS
		System.out.println("Addition of two numbers : " + (a + b)); //15 ==> Sum
		
///   	The operator - is undefined for the argument type(s) String, int
//		System.out.println("Subtraction of two numbers : "+ a-b);
		
		System.out.println("Subtraction of two numbers : "+ (a-b)); //5 ==> difference
		
		System.out.println("Multiplication  of two numbers : "+ a*b); //50==> Product
		
		System.out.println("Division of two numbers : "+ a/b); //10/5 => 2==> Quotient
		
		System.out.println("Modulus of two numbers : "+ c%d);//2 ==> Reminder

	}

}
