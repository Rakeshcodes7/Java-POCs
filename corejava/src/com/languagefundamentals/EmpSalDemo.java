package com.languagefundamentals;

import java.util.Scanner;

public class EmpSalDemo {
	Scanner sc = new Scanner(System.in);

	void main(String[] args) {
		 System.out.println(" main method called");

		 double basic = getBasicSalary();
		 double hra = hra();
		 double getLTA = getLTA();
		 double getPF = getPF();
		 double mealCoupons = mealCoupons();
		 double specialAllowances = specialAllowances();
		 double getGratuity = getGratuity();

		 double Total_salary = basic + hra + getLTA + getPF +
				 mealCoupons+ specialAllowances + getGratuity;
		 System.out.println("Total salary :" + Total_salary);
		 System.out.println("main method Ended");

	}
 double getBasicSalary() {
	 double basic = 0.0;
	 System.out.println(" Enter your basic salary :");
	 basic = sc. nextDouble();
	 return basic;
 }
  double hra () {
	  double hra;
	  System.out.println(" Enter your hra :");
	  hra = sc.nextDouble();
	  return hra;
  }

  double getLTA () {
	  System.out.println(" Enter your LTA :");
	  return sc.nextDouble();

  }
  double getPF() {
	System.out.println(" Enter your PF :");
	return sc.nextDouble();
  }
   double mealCoupons () {
	   System.out.println("Enter your meal coupons amount :");
	   return sc.nextDouble();
   }
    double specialAllowances() {
    	System.out.println(" Enter your Special Allowenaces Amount :");
    	return sc.nextDouble();
    }

    double getGratuity () {
    	System.out.println(" Enter your getGratuity Amount :");
   return sc. nextDouble();
    }

}







