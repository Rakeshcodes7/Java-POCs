package com.languagefundamentals;

import java.util.Scanner;

public class EmployeeSalaryInfo {

	Scanner sc = new Scanner(System.in);

	void main() {
		System.out.println("main method started !!");

		double basic = getBasicSalary();
		double hra = hra();
		double lta = getLTA();
		double sodexo = mealCoupons();
		double pf = getPF();
		double gratuity = getGratuity();
		double sa = getSpecialAllowances();

		double total_salary = basic + hra + lta + sodexo + pf + gratuity + sa;
		System.out.println("Employee Total Salary is : " + total_salary);

		System.out.println("main method ended !!");

		return;
	}

	double getSpecialAllowances() {
		System.out.println("Enter S A ");
		return sc.nextInt();
	}

	double getGratuity() {
		System.out.println("Enter Gratuity : ");
		return sc.nextDouble();
	}

	double getPF() {
		System.out.println("Enter PF AMount ");
		return sc.nextDouble();
	}

	double mealCoupons() {
		System.out.println("Enter Meal Coupons Amount ");
		return sc.nextDouble();
	}

	double getLTA() {
		System.out.println("Enter LTA : ");
		return sc.nextDouble();
	}

	double hra() {
		double hra;
		System.out.println("Enter your hra : ");
		hra = sc.nextDouble();
		return hra;
	}

	double getBasicSalary() {
		double basic = 0.0;
		System.out.println("Enter your Basic : ");
		basic = sc.nextDouble();
		return basic;
	}
}