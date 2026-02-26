package com.assignment;

class A
{
	A()
	{
		System.out.println("Constructor 1.");
	}
	A(int a)
	{
		System.out.println("Constructor 2.");
	}
	A(int a,int b)
	{
		System.out.println("Constructor 3.");
	}
}
public class ConstructorOverloading {

	public static void main(String[] args) {
		
		A a=new A();
		A b=new A(3);
		A c=new A(3,6);
	}
}
