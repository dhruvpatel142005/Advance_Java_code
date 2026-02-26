package com.assignment;

interface Math1
{
	void math1();
}

interface Math2
{
	void math2();
}

class Final implements Math1,Math2
{
	public void math1()
	{
		System.out.println("Math1 method from Interface 1.");
	}
	public void math2()
	{
		System.out.println("Math2 method from Interface 2.");
	}
}
public class InterfaceDemo {

	public static void main(String[] args) {
		Final obj =new Final();
		obj.math1();
		obj.math2();
	}
}
