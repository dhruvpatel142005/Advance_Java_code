package com.assignment;

public class MethodOverloadingDemo {

	void test()
	{
		System.out.println("Method Without Parameter.");
	}
	void test(int a)
	{
		System.out.println("Method With One Parameter.");
	}
	void test(double d,boolean b)
	{
		System.out.println("Method With Two Parameter.");
	}
	
	public static void main(String[] args) {
		MethodOverloadingDemo ob=new MethodOverloadingDemo();
		ob.test();
		ob.test(4);
		ob.test(30.75, true);
	}
}
