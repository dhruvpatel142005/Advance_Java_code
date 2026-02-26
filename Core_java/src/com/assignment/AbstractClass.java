package com.assignment;

abstract class Car
{
	abstract void drive();
	abstract void reverse();
	
	public void music()
	{
		System.out.println("Playing Music in Car.");
	}
}

class Suzuki extends Car
{
	public void drive()
	{
		System.out.println("Car in the drive mode.");
	}
	public void reverse()
	{
		System.out.println("Car in the reverse mode.");
	}
}


public class AbstractClass {

	public static void main(String[] args) {
		Suzuki obj =new Suzuki();
		obj.music();
		obj.drive();
		obj.reverse();
	}
	
	
}
