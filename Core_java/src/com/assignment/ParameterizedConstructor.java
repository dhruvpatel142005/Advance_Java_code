package com.assignment;


public class ParameterizedConstructor {

	int id;
	String name ="Dhruv";
	ParameterizedConstructor(int i )
	{
		id=i;
		System.out.println(id+" " + name);
	}
	public static void main(String[] args) {
		ParameterizedConstructor obj=new ParameterizedConstructor(1);
	}
}
