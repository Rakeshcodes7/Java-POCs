package com.operators;

///Write a Java program to calculate the total and average marks of a student 
///in three subjects using arithmetic operators.
public class StudentMarks {

    public static void main(String[] args) {

        int telugu = 85;
        int english = 90;
        int maths = 95;

        // Calculating total marks
        int total = telugu + english + maths;

        // Calculating average marks
        double average = total / 3.0;

        System.out.println("Telugu Marks  : " + telugu);
        System.out.println("English Marks : " + english);
        System.out.println("Maths Marks   : " + maths);

        System.out.println("Total Marks   : " + total);
        System.out.println("Average Marks : " + average);
    }
}

