package com.constructors;

public class BankAccountClass {
	int accountNumber;
	String accountHolder;
	double balance;

//	Parameterized Constructor
	BankAccountClass(int accountNumber, String accountHolder, double balance) {
		this.accountNumber = accountNumber;
		this.accountHolder = accountHolder;
		this.balance = balance;
	}

//	Copy Constructor
	BankAccountClass(BankAccountClass b) {
		this.accountNumber = b.accountNumber;
		this.accountHolder = b.accountHolder;
		this.balance = b.balance;
	}

	public static void main(String[] args) {

		System.out.println("Main Method Started");
		System.out.println("***********************");
		BankAccountClass b1 = new BankAccountClass(100001, "Rakesh", 500000.00);

		BankAccountClass b2 = new BankAccountClass(b1);

        b2.accountNumber = 100002;
		b2.balance = 7500000.00;

		// Displaying Original Account
		System.out.println("Original Account Details:");
		System.out.println("Account Number: " + b1.accountNumber);
		System.out.println("Account Holder: " + b1.accountHolder);
		System.out.println("Balance: " + b1.balance);

		System.out.println("************************");

		// Displaying Copied Account
		System.out.println("Copied Account Details:");
		System.out.println("Account Number: " + b2.accountNumber);
		System.out.println("Account Holder: " + b2.accountHolder);
		System.out.println("Balance: " + b2.balance);
		System.out.println("************************");
		System.out.println("Main Method Ended");

	}
}
