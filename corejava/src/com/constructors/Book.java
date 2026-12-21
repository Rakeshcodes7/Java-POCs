package com.constructors;

// 5. Book – Create a constructor with title, author and price. Display book details.
public class Book {

	String title;
	String author;
	double price;

	Book(String title, String author, double price) {
		this.title = title;
		this.author = author;
		this.price = price;
	}

	public static void main(String[] args) {

		System.out.println("Main method Started");
		System.out.println("*********************");

		Book b1 = new Book("Java", "Herbert Schildt", 850.00);
		Book b2 = new Book("Wings of Fire", "A. P. J. Abdul Kalam", 250.00);
		Book b3 = new Book("Rich Dad Poor Dad", "Robert Kiyosaki", 399.00);

		b1.displayBookInfo();
		b2.displayBookInfo();
		b3.displayBookInfo();
		System.out.println("Main method Ended");

	}

	void displayBookInfo() {
		System.out.println("Book Title : " + title);
		System.out.println("Book Author : " + author);
		System.out.println("Book Price : " + price);
		System.out.println("*********************");


	}
}
