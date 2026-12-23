package com.javapoc;

import java.util.Scanner;

public class MarriageMatrimonial {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("*************************************");
        System.out.println("    Welcome to Marriage Matrimony");
        System.out.println("*************************************");

        // Profile Registration

        System.out.println("\n---- Profile Registration ----");

        System.out.print("Enter your Name: ");
        String name = sc.nextLine();

        System.out.print("Enter your Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter your Gender (Male/Female): ");
        String candidateGender = sc.nextLine();

        System.out.print("Enter Preferred Partner Gender (Male/Female): ");
        String preferredGender = sc.nextLine();

        System.out.print("Enter your Qualification: ");
        String qualification = sc.nextLine();

        System.out.print("Enter your Occupation: ");
        String occupation = sc.nextLine();

        System.out.print("Enter Marital Status (Single/Divorced/Widowed): ");
        String status = sc.nextLine();

        // Profile Information

        System.out.println("\n========== PROFILE INFORMATION ==========");

        System.out.println("Candidate Name: " + name);
        System.out.println("Candidate Age: " + age);
        System.out.println("Candidate Gender: " + candidateGender);
        System.out.println("Preferred Partner Gender: " + preferredGender);
        System.out.println("Qualification: " + qualification);
        System.out.println("Occupation: " + occupation);
        System.out.println("Marital Status: " + status);

        // Age Eligibility Verification

        System.out.println("\n---- Age Eligibility Verification ----");

        boolean ageEligible = false;

        if (age < 18) {
            System.out.println("You are below the minimum age for this POC.");
        }
        else if (age >= 20 && age <= 25) {
            System.out.println(name + ", your age is suitable for this match.");
            ageEligible = true;
        }
        else if (age > 25 && age <= 40) {
            System.out.println("You are eligible for registration.");
            ageEligible = true;
        }
        else if (age > 40) {
            System.out.println("You are outside the selected age range.");
        }
        else {
            System.out.println("Invalid age.");
        }

        // Marital Status Verification

        System.out.println("\n---- Marital Status Verification ----");

        boolean maritalEligible = false;

        if (status.equalsIgnoreCase("Single")) {
            System.out.println("You are eligible for registration.");
            maritalEligible = true;
        }
        else if (status.equalsIgnoreCase("Divorced")) {
            System.out.println("You are eligible for registration.");
            maritalEligible = true;
        }
        else if (status.equalsIgnoreCase("Widowed")) {
            System.out.println("You are eligible for registration.");
            maritalEligible = true;
        }
        else {
            System.out.println("Invalid marital status.");
        }

        // Education Verification

        System.out.println("\n---- Education Verification ----");

        boolean educationValid = false;

        if (qualification.equalsIgnoreCase("SSC")) {
            System.out.println("SSC Qualification Verified.");
            educationValid = true;
        }
        else if (qualification.equalsIgnoreCase("Intermediate")) {
            System.out.println("Intermediate Qualification Verified.");
            educationValid = true;
        }
        else if (qualification.equalsIgnoreCase("Diploma")) {
            System.out.println("Diploma Qualification Verified.");
            educationValid = true;
        }
        else if (qualification.equalsIgnoreCase("Degree")
                || qualification.equalsIgnoreCase("BA")
                || qualification.equalsIgnoreCase("B.Tech")
                || qualification.equalsIgnoreCase("MCA")
                || qualification.equalsIgnoreCase("MBA")
                || qualification.equalsIgnoreCase("M.Tech")
                || qualification.equalsIgnoreCase("PhD")) {
            System.out.println("Higher Education Qualification Verified.");
            educationValid = true;
        }
        else if (qualification.equalsIgnoreCase("No Formal Education")) {
            System.out.println("No formal educational qualification.");
            educationValid = true;
        }
        else {
            System.out.println("Invalid Qualification.");
        }

        // Occupation Verification

        System.out.println("\n---- Occupation Verification ----");

        boolean occupationValid = false;

        if (occupation.equalsIgnoreCase("Software Engineer")) {
            System.out.println("Occupation: IT Professional");
            occupationValid = true;
        }
        else if (occupation.equalsIgnoreCase("Government Employee")) {
            System.out.println("Occupation: Government Employee");
            occupationValid = true;
        }
        else if (occupation.equalsIgnoreCase("Doctor")) {
            System.out.println("Occupation: Medical Professional");
            occupationValid = true;
        }
        else if (occupation.equalsIgnoreCase("Teacher")) {
            System.out.println("Occupation: Education Professional");
            occupationValid = true;
        }
        else if (occupation.equalsIgnoreCase("Business")) {
            System.out.println("Occupation: Business Owner");
            occupationValid = true;
        }
        else if (occupation.equalsIgnoreCase("Private Employee")) {
            System.out.println("Occupation: Private Sector Employee");
            occupationValid = true;
        }
        else if (occupation.equalsIgnoreCase("Farmer")) {
            System.out.println("Occupation: Agriculture Professional");
            occupationValid = true;
        }
        else if (occupation.equalsIgnoreCase("Other")) {
            System.out.println("Occupation: Other");
            occupationValid = true;
        }
        else {
            System.out.println("Invalid Occupation.");
        }

        // Partner Preference Matching

        System.out.println("\n---- Partner Preference Matching ----");

        boolean genderValid = false;

        if (candidateGender.equalsIgnoreCase("Male")
                && preferredGender.equalsIgnoreCase("Female")) {
            System.out.println("Searching for Female Candidates...");
            genderValid = true;
        }
        else if (candidateGender.equalsIgnoreCase("Female")
                && preferredGender.equalsIgnoreCase("Male")) {
            System.out.println("Searching for Male Candidates...");
            genderValid = true;
        }
        else {
            System.out.println("Invalid gender combination for this POC.");
        }

        // Final Profile Approval

        System.out.println("\n========== FINAL PROFILE STATUS ==========");

        if (ageEligible && maritalEligible && educationValid
                && occupationValid && genderValid) {

            System.out.println("Congratulations " + name + "!");
            System.out.println("Your profile has been submitted successfully.");
            System.out.println("Your profile is waiting for admin approval.");

        }
        else {
            System.out.println("Profile submission unsuccessful.");
            System.out.println("Please check your details and try again.");
        }

        System.out.println("==========================================");

        sc.close();
	}
}
