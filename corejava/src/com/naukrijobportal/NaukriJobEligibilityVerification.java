package com.naukrijobportal;

import java.util.Scanner;

public class NaukriJobEligibilityVerification {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		// Candidate Details
		System.out.println("==================================");
		System.out.println("       NAUKRI JOB PORTAL");
		System.out.println("==================================");

		System.out.print("Enter Candidate Name: ");
		String name = sc.nextLine();

		System.out.print("Enter Age: ");
		int age = sc.nextInt();
		sc.nextLine();

		System.out.print("Enter Qualification: ");
		String qualification = sc.nextLine();

		System.out.print("Enter Graduation Percentage: ");
		double percentage = sc.nextDouble();

		System.out.print("Enter Experience (Years): ");
		int experience = sc.nextInt();
		sc.nextLine();

		System.out.print("Enter Preferred Location: ");
		String location = sc.nextLine();

		System.out.print("Enter Job Role: ");
		String jobRole = sc.nextLine();

		System.out.print("Enter Java Marks (out of 100): ");
		int javaMarks = sc.nextInt();

		System.out.print("Enter SQL Marks (out of 100): ");
		int sqlMarks = sc.nextInt();

		System.out.print("Enter Expected Salary: ");
		double expectedSalary = sc.nextDouble();

		System.out.print("Enter Offered Salary: ");
		double offeredSalary = sc.nextDouble();

		System.out.print("Resume Uploaded? (true/false): ");
		boolean resumeUploaded = sc.nextBoolean();

		System.out.println("\n==================================");
		System.out.println("       CANDIDATE PROFILE");
		System.out.println("==================================");

		System.out.println("Candidate Name: " + name);
		System.out.println("Age: " + age);
		System.out.println("Qualification: " + qualification);
		System.out.println("Percentage: " + percentage);
		System.out.println("Experience: " + experience + " Years");
		System.out.println("Location: " + location);
		System.out.println("Job Role: " + jobRole);

		// 1. Age Eligibility
		System.out.println("\n--- AGE VERIFICATION ---");

		if (age >= 18 && age <= 60) {
			System.out.println("Age requirement satisfied.");
			System.out.println("Candidate can proceed.");
		} else if (age < 18) {
			System.out.println("Candidate is below 18 years.");
			System.out.println("Not eligible for registration.");
		} else {
			System.out.println("Age exceeds the allowed limit.");
			System.out.println("Registration cannot proceed.");
		}

		// 2. Qualification Eligibility
		System.out.println("\n--- QUALIFICATION VERIFICATION ---");

		if (qualification.equalsIgnoreCase("B.Sc") || qualification.equalsIgnoreCase("B.Tech")
				|| qualification.equalsIgnoreCase("BCA") || qualification.equalsIgnoreCase("MCA")) {

			System.out.println("Valid qualification.");
			System.out.println("Candidate meets qualification criteria.");

		} else {
			System.out.println("Qualification not accepted.");
			System.out.println("Candidate does not meet the criteria.");
		}

		// 3. Percentage Eligibility
		System.out.println("\n--- PERCENTAGE VERIFICATION ---");

		if (percentage >= 75) {
			System.out.println("Excellent academic performance.");
			System.out.println("Candidate qualifies for priority screening.");
		} else if (percentage >= 60) {
			System.out.println("Minimum percentage requirement satisfied.");
			System.out.println("Candidate can apply.");
		} else {
			System.out.println("Percentage is below 60%.");
			System.out.println("Candidate is not eligible.");
		}

		// 4. Experience Verification
		System.out.println("\n--- EXPERIENCE VERIFICATION ---");

		if (experience == 0) {
			System.out.println("Candidate is a Fresher.");
			System.out.println("Eligible for entry-level openings.");
		} else if (experience <= 2) {
			System.out.println("Candidate is a Junior Developer.");
			System.out.println("Eligible for junior-level openings.");
		} else if (experience <= 5) {
			System.out.println("Candidate is an Experienced Developer.");
			System.out.println("Eligible for mid-level openings.");
		} else if (experience <= 40) {
			System.out.println("Candidate is a Senior Developer.");
			System.out.println("Eligible for senior-level openings.");
		} else {
			System.out.println("Invalid experience entered.");
		}

		// 5. Location Verification
		System.out.println("\n--- LOCATION VERIFICATION ---");

		if (location.equalsIgnoreCase("Hyderabad") || location.equalsIgnoreCase("Bangalore")
				|| location.equalsIgnoreCase("Chennai")) {

			System.out.println("Preferred location available.");
			System.out.println("Searching jobs in " + location + ".");

		} else {
			System.out.println("Preferred location not available.");
			System.out.println("Try another location.");
		}

		// 6. Job Role Verification
		System.out.println("\n--- JOB ROLE VERIFICATION ---");

		if (jobRole.equalsIgnoreCase("Java Developer")) {
			System.out.println("Java Developer role selected.");
			System.out.println("Java technical assessment required.");
		} else if (jobRole.equalsIgnoreCase("Python Developer")) {
			System.out.println("Python Developer role selected.");
			System.out.println("Python technical assessment required.");
		} else if (jobRole.equalsIgnoreCase("SQL Developer")) {
			System.out.println("SQL Developer role selected.");
			System.out.println("SQL technical assessment required.");
		} else {
			System.out.println("Selected job role is unavailable.");
		}

		// 7. Technical Skills Verification
		System.out.println("\n--- TECHNICAL SKILLS VERIFICATION ---");

		if (javaMarks >= 70 && sqlMarks >= 60) {
			System.out.println("Excellent technical knowledge.");
			System.out.println("Candidate qualifies for technical interview.");
		} else if (javaMarks >= 50 && sqlMarks >= 50) {
			System.out.println("Average technical knowledge.");
			System.out.println("Candidate requires further evaluation.");
		} else {
			System.out.println("Technical requirements not satisfied.");
			System.out.println("Candidate is not shortlisted.");
		}

		// 8. Resume Verification
		System.out.println("\n--- RESUME VERIFICATION ---");

		if (resumeUploaded) {
			System.out.println("Resume successfully uploaded.");
			System.out.println("Profile is ready for recruiter review.");
		} else {
			System.out.println("Resume not uploaded.");
			System.out.println("Please upload your resume.");
		}

		// 9. Salary Negotiation
		System.out.println("\n--- SALARY NEGOTIATION ---");

		if (offeredSalary >= expectedSalary) {
			System.out.println("Salary expectation satisfied.");
			System.out.println("Candidate can accept the offer.");
		} else if (offeredSalary >= expectedSalary * 0.90) {
			System.out.println("Salary is slightly below expectation.");
			System.out.println("Candidate can negotiate with HR.");
		} else {
			System.out.println("Offered salary is too low.");
			System.out.println("Candidate may reject the offer.");
		}

		// 10. Final Application Status
		System.out.println("\n==================================");
		System.out.println("       FINAL APPLICATION STATUS");
		System.out.println("==================================");

		if (age >= 18 && age <= 60 && percentage >= 60 && resumeUploaded && javaMarks >= 50 && sqlMarks >= 50
				&& experience >= 0 && experience <= 40
				&& (qualification.equalsIgnoreCase("B.Sc") || qualification.equalsIgnoreCase("B.Tech")
						|| qualification.equalsIgnoreCase("BCA") || qualification.equalsIgnoreCase("MCA"))
				&& (location.equalsIgnoreCase("Hyderabad") || location.equalsIgnoreCase("Bangalore")
						|| location.equalsIgnoreCase("Chennai"))
				&& (jobRole.equalsIgnoreCase("Java Developer") || jobRole.equalsIgnoreCase("Python Developer")
						|| jobRole.equalsIgnoreCase("SQL Developer"))) {

			System.out.println("Congratulations " + name + "!");
			System.out.println("Your application is shortlisted.");
			System.out.println("Your profile is forwarded to the recruiter.");

			if (offeredSalary >= expectedSalary) {
				System.out.println("Salary requirement satisfied.");
			} else {
				System.out.println("Salary negotiation is required.");
			}

		} else {
			System.out.println("Sorry " + name + "!");
			System.out.println("Your application is not shortlisted.");
			System.out.println("Please check the eligibility requirements.");
		}

		System.out.println("\n==================================");
		System.out.println(" Thank You for Using Naukri Portal");
		System.out.println("==================================");

		sc.close();
	}
}
