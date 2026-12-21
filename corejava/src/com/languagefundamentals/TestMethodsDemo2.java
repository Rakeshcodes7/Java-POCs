package com.languagefundamentals;

//ii) No return type + With Parameters --> Arithmetic Operators
public class TestMethodsDemo2 {

	public static void main(String[] args) {
		System.out.println("main method started ");

//		call by values
		addition(10, 20, 30);
		subtraction(100, 50);
		multiplication(5.5F, 7.8F);
		division(100, 2);
		modulus(98, 4);
		System.out.println("main method ended ");
	}

	static void modulus(int a, int b) {
		System.out.println("Modulus method called ");
		System.out.println("modulus of two numbers : " + a % b);// Reminder
	}

	static void division(int a, float b) {
		System.out.println("Divison method called ");
		System.out.println("Divison of two numbers : " + a / b);// Quotient
	}

	static void multiplication(float a, float b) {
		System.out.println("multiplication method called ");
		System.out.println("multiplication of two numbers : " + a * b);
	}

	static void subtraction(int a, int b) {
		System.out.println("Subtarction method called ");
//		The operator - is undefined for the argument type(s) String, int
//		System.out.println("subtraction of two numbers : " + a - b);
		System.out.println("subtraction of two numbers : " + (a - b));
	}

	// Whenever the method is with parameters, the method must called by arguments.
	static void addition(int a, int b, int c) {
		System.out.println("addition method called ");
//		BODMAS
		System.out.println("Addition of three numbers : " + (a + b + c));// 102030
	}

}
