package com.constructors;

public class Bike {
	String brand;
	String model;
	String colour;
	double price;
	int year;
//	No-Arg constructor
	Bike(){
		brand = "Royal Enfield";
		model = "Classic";
		colour = "black";
		price = 350000.00;
		year = 2026;

	}

	public static void main(String[] args) {
		Bike obj = new Bike();
		System.out.println("Main method started");

		System.out.println("Bike Brand :"+ obj.brand);
		System.out.println("Bike Model :"+ obj.model);
		System.out.println("Bike Colour :"+ obj.colour);
		System.out.println("Bike Price :"+ obj.price);
		System.out.println("Bike Year :"+ obj.year);
		System.out.println("**************************");
		System.out.println("Main method Ended");

	}

}
