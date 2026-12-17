package com.constructors;


public class ElectricityBill {

    int customerId;
    String customerName;
    int unitsConsumed;

    // Parameterized Constructor
    ElectricityBill(int customerId, String customerName,
            int unitsConsumed) {

        this.customerId = customerId;
        this.customerName = customerName;
        this.unitsConsumed = unitsConsumed;
    }

    // Calculate Electricity Bill
    double calculateBill() {

        double bill = 0;

        if (unitsConsumed <= 100) {
            bill = unitsConsumed * 2;
        }
        else if (unitsConsumed <= 200) {
            bill = (100 * 2) +
                   ((unitsConsumed - 100) * 3);
        }
        else if (unitsConsumed <= 300) {
            bill = (100 * 2) +
                   (100 * 3) +
                   ((unitsConsumed - 200) * 5);
        }
        else {
            bill = (100 * 2) +
                   (100 * 3) +
                   (100 * 5) +
                   ((unitsConsumed - 300) * 7);
        }

        return bill;
    }

    // Calculate Surcharge
    double calculateSurcharge() {

        if (calculateBill() > 1000) {
            return calculateBill() * 0.05;
        }
        else {
            return 0;
        }
    }

    // Calculate Total Bill
    double calculateTotalBill() {
        return calculateBill() + calculateSurcharge();
    }

    // Determine Consumption Category
    String consumptionCategory() {

        if (calculateTotalBill() < 500) {
            return "Low Consumption";
        }
        else if (calculateTotalBill() <= 1500) {
            return "Moderate Consumption";
        }
        else {
            return "High Consumption";
        }
    }

    // Display Customer Bill
    void displayBill() {

        System.out.println("Customer ID : " + customerId);

        System.out.println("Customer Name : " + customerName);
        
        System.out.println("Units Consumed : " + unitsConsumed);

        System.out.println("Electricity Bill : Rs." + calculateBill());

        System.out.println("Surcharge : Rs." + calculateSurcharge());

        System.out.println("Total Bill : Rs." + calculateTotalBill());

        System.out.println("Category : " + consumptionCategory());
    }

    public static void main(String[] args) {

        System.out.println("ELECTRICITY BILL MANAGEMENT");
        System.out.println("==============================");

        ElectricityBill e1 =
            new ElectricityBill(101, "Rakesh", 80);

        ElectricityBill e2 =
            new ElectricityBill(102, "Shankar", 180);

        ElectricityBill e3 =
            new ElectricityBill(103, "Vardhan", 350);

        e1.displayBill();

        System.out.println("------------------------------");

        e2.displayBill();

        System.out.println("------------------------------");

        e3.displayBill();
    }
}
