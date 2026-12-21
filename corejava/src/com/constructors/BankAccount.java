package com.constructors;

public class BankAccount{
	int accountNumber;
	String accountHolder;
	double accountBalance;

	BankAccount(){
		this(10001);
//	System.out.println("No-argument constructor is called");
	}

	BankAccount(int accountNumber){
		this(accountNumber, "Rakesh");
//		System.out.println("one-parameter constructor");
	}

	BankAccount(int accountNumber,String accountHolder){
		this(accountNumber, accountHolder, 500000.00);
//		System.out.println("two-parameter constructor");
	}

	BankAccount(int accountNumber,String accountHolder,double accountBalance){
		this.accountNumber = accountNumber;
		this.accountHolder = accountHolder;
		this.accountBalance  = accountBalance;
//		System.out.println("three-parameter constructor");
	}

	public static void main(String[] args) {
		 System.out.println("Bank Account Information :");
		 System.out.println("**********************");

		BankAccount b1 = new BankAccount();

		b1.displayAccountInfo();
		System.out.println("***********************");
	}

 void displayAccountInfo(){

	 System.out.println("Account Number : " + accountNumber);
	 System.out.println("Account Holder : " + accountHolder);
	 System.out.println("Account Balance : " + accountBalance);

 }
}
