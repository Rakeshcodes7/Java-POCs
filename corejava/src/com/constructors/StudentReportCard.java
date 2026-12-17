
package com.constructors;

public class StudentReportCard {

    int studentId;
    String studentName;
    int teluguMarks;
    int englishMarks;
    int mathMarks;

    // Parameterized Constructor
    StudentReportCard(int studentId, String studentName,
            int teluguMarks, int englishMarks, int mathMarks) {

        this.studentId = studentId;
        this.studentName = studentName;
        this.teluguMarks = teluguMarks;
        this.englishMarks = englishMarks;
        this.mathMarks = mathMarks;
    }

    // Calculate Total Marks
    int totalMarks() {
        return teluguMarks + englishMarks + mathMarks;
    }

    // Calculate Percentage
    double calculatePercentage() {
        return (totalMarks() / 300.0) * 100;
    }

    // Calculate Average
    double calculateAverage() {
        return totalMarks() / 3.0;
    }

    // Calculate Grade
    String calculateGrade() {

        double percentage = calculatePercentage();

        if (percentage >= 90) {
            return "A+";
        }
        else if (percentage >= 80) {
            return "A";
        }
        else if (percentage >= 70) {
            return "B";
        }
        else if (percentage >= 60) {
            return "C";
        }
        else {
            return "Fail";
        }
    }

    public static void main(String[] args) {

        System.out.println("STUDENT REPORT CARD");
        System.out.println("========================");

        StudentReportCard s1 =
            new StudentReportCard(101, "Rakesh", 90, 95, 97);

        StudentReportCard s2 =
            new StudentReportCard(102, "Shankar", 92, 90, 94);

        StudentReportCard s3 =
            new StudentReportCard(103, "Vardhan", 90, 98, 93);

        s1.displayStudentDetails();

        System.out.println("------------------------");

        s2.displayStudentDetails();

        System.out.println("------------------------");

        s3.displayStudentDetails();
    }

    // Display Student Details
    void displayStudentDetails() {

        System.out.println("Student ID : " + studentId);
        System.out.println("Student Name : " + studentName);
        System.out.println("Telugu Marks : " + teluguMarks);
        System.out.println("English Marks : " + englishMarks);
        System.out.println("Mathematics Marks : " + mathMarks);

        System.out.println("Total Marks : " + totalMarks());

        System.out.printf("Percentage : %.2f%%%n",
                calculatePercentage());

        System.out.printf("Average Marks : %.2f%n",
                calculateAverage());

        System.out.println("Grade : " + calculateGrade());
    }
}
