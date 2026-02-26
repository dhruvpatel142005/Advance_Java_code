package com.assignment;
class Hierarchy
{
	void show()
	{
		System.out.println("This is A parent class of  Child1.");
	}
}
class Child1 extends Hierarchy
{
	void show1()
	{
		System.out.println("This is A parent class of  Child2 and Child class of Hierarchy.");
	}
}
class Child2 extends Child1
{
	void show2()
	{
		System.out.println("This is A child class of  Child1.");
	}
}
public class MultilevelInheritance {
	public static void main(String[] args) {
		Child2 obj = new Child2();
		obj.show();
		obj.show1();
		obj.show2();
	}
}
