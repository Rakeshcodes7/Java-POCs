package com.operators;

public class TestUnaryOpDemo1 {

	public static void main(String[] args) {
		
		int a = 10;
		int b = 20;
		
		System.out.println(++a);// Pre-Increment
		System.out.println(a++);// Post-Increment
		System.out.println(--b);// Pre-Decrement
		System.out.println(b--);// Post-Decrement
		
		System.out.println("A value is : "+ a);
		System.out.println("B value is : "+ b);
		
		
		int x = +5;
		int y = -6;
		
		System.out.println(x); // 5 --> unary plus
		System.out.println(y); // -6 --> unary minus

	}

}
