package com.corejava;

public class GST {

	long BankBalance = 5000000L;
	int MobilePrice = 150000;
	float gst = 18.5F;
	double Discount = 12.5;

	void main(String[] args) {

		double gstAmount = (MobilePrice * gst) / 100;
		double discountAmount = (MobilePrice * Discount) / 100;
		double finalPrice = MobilePrice + gstAmount- discountAmount;
		double CurrentBalance = BankBalance -finalPrice ;

		System.out.println("Innitial Bank Balance :" + BankBalance);
		System.out.println("Mobile Price :"+ MobilePrice );
		System.out.println("GST Amount :" + gstAmount);
		System.out.println("Discount :"+ discountAmount);
		System.out.println("Final Price :"+ finalPrice);
		System.out.println("Current Bank Balance :"+ CurrentBalance);

	}

}
