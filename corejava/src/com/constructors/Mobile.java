package com.constructors;

// 1. Mobile – Create a default constructor and initialize brand, price and RAM.
public class Mobile {
	String brand = "Realme";
	double price = 32;
	int ram = 128;

//	Mobile() {
//		brand = "Realme";
//		price = 30000.00;
//		ram = 12;
//	}
//   parameterized constructor
//	Mobile(String brand, double price, int ram) {
//		this.brand = brand;
//		this.price = price;
//		this.ram = ram;
//	}

	public static void main(String[] args) {
		Mobile obj = new Mobile();
		System.out.println("Mobile Brand : "+ obj.brand);
		System.out.println("Mobile Price : "+ obj.price);
		System.out.println("Mobile RAM : "+ obj.ram);
	}
}


//		Mobile obj1 = new Mobile("Apple", 80000.00, 8);
//		Mobile obj2 = new Mobile("Oneplus", 45000.00, 6);

//		System.out.println(obj.brand+" "+ obj.price+" "+ obj.ram);
//		System.out.println(obj1.brand+" "+obj1.price + " " + obj1.ram);
//		System.out.println(obj2.brand+" "+obj2.price + " " + obj2.ram);

