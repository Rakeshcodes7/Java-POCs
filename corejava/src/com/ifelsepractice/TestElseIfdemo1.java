package com.ifelsepractice;


import java.util.Scanner;

public class TestElseIfdemo1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int correctPin = 2233;
        int attempts = 0;
        while (attempts < 3) {
            System.out.print("Enter SBI ATM PIN: ");
            int pin = sc.nextInt();
            attempts++;
            if (pin == correctPin) {

                System.out.println("PIN verified successfully!");
                System.out.println("Welcome to SBI ATM.");
                
                break;
                
            } else if (attempts < 3) {
                System.out.println("Wrong PIN! Try again.");
                System.out.println("Remaining chances: " + (3 - attempts));
            } else {
                System.out.println("Your ATM card is blocked!");
                System.out.println("You have exhausted all 3 attempts.");
            }
        }

        sc.close();
    }
}

