package com.constructors;

public class Animal1 {

	String breed;
	int age;

	public static void main(String[] args) {

		System.out.println(" Parent method Started");

		System.out.println(" Parent method Ended");
	}
}

class Rakesh extends Animal1{
	String breedName = "German Shephard" ;
	int age = 4;
	public static void main(String[] args) {

		System.out.println("Child method Started");
		System.out.println("*********************");
		 Rakesh obj = new Rakesh();
		 obj.dogInfo();
		 System.out.println("*********************");
		System.out.println("Child method Ended");
	}

	 void dogInfo(){
		 System.out.println("Dog Breed : " + this.breedName);
		 System.out.println("Dog Age : " + this.age);
		 System.out.println("----------- Child------------");
		 System.out.println("Dog Breed : " + super.breed);
		 System.out.println("Dog Age : " + super.age);

	}

}
