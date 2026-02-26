package com.assignment;

class T1
{
	void show()
	{
		System.out.println("This is the method of T1 class.");
	}
}
class T2 extends T1
{
	
	void show()
	{
		super.show();
		System.out.println("This is the method of T2 class.");
	}
}
public class MethodOverriding {

	public static void main(String[] args) {
		T2 obj=new T2();
		obj.show();
	}
}
