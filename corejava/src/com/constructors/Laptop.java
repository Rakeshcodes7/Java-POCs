package com.constructors;

///6. Laptop – Create two overloaded constructors with different parameters.
public class Laptop {
	String brand;
    int ram;
    double price;
//    Constructor Chaining
    Laptop(String brand, int ram){
    	this(brand, ram, 0.0);
    	  System.out.println("Two-parameter constructor");
    }

    Laptop(String brand, int ram, double price){
    	this.brand=brand;
    	this.ram=ram;
    	this.price=price;
    }
	public static void main(String[] args) {
		System.out.println("Main method Sterted");
		System.out.println("*******************");

		Laptop obj1 = new Laptop("Dell", 128);
		Laptop obj2 = new Laptop("Lenovo", 256, 80000.0);

		obj1.displayLaptopInfo();
		obj2.displayLaptopInfo();
		System.out.println("Main method ended");
	}

	void displayLaptopInfo(){

		System.out.println("Laptop Brand : " + brand );
		System.out.println("Laptop RAM : " + ram );
		System.out.println("Laptop Price : " + price );
		System.out.println("*******************");

	}
}
