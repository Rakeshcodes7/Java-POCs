package com.constructors;
//  ParameterizedConstructor
public class ParameterizedConstructor {
    int id;
    String name;

    ParameterizedConstructor(int a, String b){
    	id = a;
    	name = b;
    }

	public static void main(String[] args) {
		ParameterizedConstructor s1 = new ParameterizedConstructor(101, "Rakesh") ;
		ParameterizedConstructor s2 = new ParameterizedConstructor(102, "Ram");

		System.out.println(s1.id+ " "+ s1.name);
		System.out.println(s2.id+ " "+ s2.name);

	}

}
