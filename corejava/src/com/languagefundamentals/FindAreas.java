package com.languagefundamentals;

//iv) With Return type + WIth Parameters
import java.util.Scanner;

//WAP to print the AReas of below.
//Area of Triangle : 0.5 * base * height
//Area of Rectangle : Length * breadth
//Area of Square : Side & Side
//Area of Of Circle : PI * r * r
public class FindAreas {

	void main() {
		System.out.println("main method started ");

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Base : ");
		double base = sc.nextDouble();
		System.out.println("Enter Height : ");
		double height = sc.nextDouble();

		double arTri = getAreaOfTriangle(base, height);
		System.out.println("Area Of Triangle is  : " + arTri);

		System.out.println("Enter Radius : ");
		double radius = sc.nextDouble();
		double arCir = getAreaOfcircle(radius);
		System.out.println("Area Of circle : " + arCir);

		System.out.println("Enter Length : ");
		double l = sc.nextDouble();
		System.out.println("Enter Breadth : ");
		double b = sc.nextDouble();
		double arRec = getAreaOfRectangle(l, b);
		System.out.println("Area Of rectangle is : " + arRec);

		System.out.println("Enter Side : ");
		float s = sc.nextFloat();
		double arSq = getAreaOfSquare(s);
		System.out.println("Area of Square : " + arSq);

		System.out.println("main method ended ");
	}

	double getAreaOfcircle(double radius) {
		return Math.PI * radius * radius;
	}

	double getAreaOfTriangle(double base, double height) {
		double arTri = 0.0;
		arTri = 0.5 * base * height;
		return arTri;
	}

	double getAreaOfRectangle(double length, double breadth) {
		return length * breadth;
	}

	double getAreaOfSquare(float side) {
		return side * side;
	}

}
