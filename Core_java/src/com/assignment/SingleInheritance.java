package com.assignment;
class Parent
{
	void show()
	{
		System.out.println("This is a parent class.");
	}
}
class Child extends Parent
{
	void show1()
	{
		System.out.println("This is a child class.");
	}
}
public class SingleInheritance {

	public static void main(String[] args) {
		Child obj=new Child();
		obj.show();
		obj.show1();
	}
}
