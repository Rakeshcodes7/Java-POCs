package com.constructors;

// No-Argument Constructor
public class No_ArgConstructor {
     int id;
     String name;

     No_ArgConstructor(){
    	 id = 100;
    	 name= "Rakesh";

     }
	public static void main(String[] args) {
//  Object Creation
		No_ArgConstructor obj = new No_ArgConstructor();
		System.out.println(obj.id);
		System.out.println(obj.name);

	}

}
