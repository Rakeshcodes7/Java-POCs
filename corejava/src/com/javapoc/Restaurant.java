package com.javapoc;

import java.util.Scanner;

public class Restaurant {

	public static void main(String[] args) {
		System.out.println("----Welcome to RK Restaurant----");
		Scanner sc = new Scanner(System.in);
		String yn = "";

		double total_bill = 0;

		do {
			System.out.print("Enter a category (Veg or Non-Veg) :");
			String catg = sc.next();

			switch (catg) {

			case "veg" -> {
				String vyn = "";
				double vegTotalBill = 0;

				do {
					System.out.println("Enter a veg Item : ");
					String item = sc.next();

					switch (item) {

					case "vb" -> {
						double vbprice = 200.00;
						System.out.println("Veg Biriyani : " + vbprice);
						vegTotalBill = vegTotalBill + vbprice;
					}

					case "pb" -> {
						double pbPrice = 250.00;
						System.out.println("Paneer Biriyani : " + pbPrice);
						vegTotalBill = vegTotalBill + pbPrice;
					}
					
					case "mb" -> {
					    double mbPrice = 350.00;
					    System.out.println("Mushroom Biriyani : " + mbPrice);
					    vegTotalBill = vegTotalBill + mbPrice;
					}

					case "gb" -> {
					    double gbPrice = 250.00;
					    System.out.println("Gobi Biriyani : " + gbPrice);
					    vegTotalBill = vegTotalBill + gbPrice;
					}

					case "sb" -> {
					    double sbPrice = 300.00;
					    System.out.println("Soya Chunks Biriyani : " + sbPrice);
					    vegTotalBill = vegTotalBill + sbPrice;
					}

					default -> System.out.println("Entered item is not available !!");

					}

					System.out.println("Do you want to continue with other Veg Items..?");
					System.out.println("click Y for Yes N for No");
					vyn = sc.next();

				} while (vyn.equalsIgnoreCase("y"));
				System.out.println("Total Veg Price : " + vegTotalBill);
				total_bill = total_bill + vegTotalBill;
				System.out.println("******************************");
				System.out.println("Do you want to continue ?");
				System.out.println("click Y for Yes N for No");				
				yn = sc.next();

			}

			case "non-veg" -> {
				String nvyn = "";
				double non_vegTotalBill = 0;

				do {
					System.out.println("Enter a Non-veg Item : ");
					String item = sc.next();

					switch (item) {

					case "cb" -> {
						double cbBiriyaniPrice = 300.00;
						System.out.println("Chicken Biriyani : "+  cbBiriyaniPrice);
						non_vegTotalBill = non_vegTotalBill + cbBiriyaniPrice;

					}

					case "mb" -> {
						double mbBiriyaniPrice = 450.00;
						System.out.println("Mutton Biriyani : " + mbBiriyaniPrice);
						non_vegTotalBill = non_vegTotalBill + mbBiriyaniPrice;
					}
					case "fb" -> {
					    double fbBiriyaniPrice = 350.00;
					    System.out.println("Fish Biriyani : " + fbBiriyaniPrice);
					    non_vegTotalBill = non_vegTotalBill + fbBiriyaniPrice;
					}

					case "pb" -> {
					    double pbBiriyaniPrice = 400.00;
					    System.out.println("Prawns Biriyani : " + pbBiriyaniPrice);
					    non_vegTotalBill = non_vegTotalBill + pbBiriyaniPrice;
					}

					case "egb" -> {
					    double egbBiriyaniPrice = 180.00;
					    System.out.println("Egg Biriyani : " + egbBiriyaniPrice);
					    non_vegTotalBill = non_vegTotalBill + egbBiriyaniPrice;
					}

					default -> System.out.println("Entered Non-veg item is not available : ");

					}

					System.out.println("Do you want to continue with Non-veg Items?");
					System.out.println("click Y for Yes N for No");	
					nvyn = sc.next();

				} while (nvyn.equalsIgnoreCase("y"));

				System.out.println("Total Non veg Bill : " + non_vegTotalBill);
				System.out.println("****************************");
				total_bill = total_bill + non_vegTotalBill;
				System.out.println("Do you want to continue with another category ..?");
				System.out.println("click Y for Yes N for No");	
				yn = sc.next();
			}
			
			default -> System.out.println("Entered category is not available  !!");
			}

		} while (yn.equalsIgnoreCase("y"));

		System.out.println("Your Totale Bill is : " + total_bill);
		sc.close();

	}

}