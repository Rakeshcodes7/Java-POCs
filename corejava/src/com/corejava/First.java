package com.corejava;

public class First {
	Byte b;
	Short s;
	Integer i ;
	Long l;
	Float f;
	Double d;
	Character  c;
    Boolean boo;

	public static void main(String[] args) {
	First i= new First();

	i.b = 100;
	i.s = 200;
	i.i = 300;
	i.l = 400L;
	i.f = 50.0F;
	i.d = 60.00d;
	i.c = 'R';
	i.boo = true;

	System.out.println("Byte value:"+ i.b);
	System.out.println("Short value:"+ i.s);
	System.out.println("Integer value:"+ i.i);
	System.out.println("Long value:"+ i.l);
	System.out.println("Float value:"+ i.f);
	System.out.println("Double value:"+ i.d);
	System.out.println("Charector value:"+ i.c);
	System.out.println("Boolean value:"+ i.boo);
	int a = i.i;

	}

}
