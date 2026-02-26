package com.assignment;

class Student
{
	String sname="Dhruv Patel";
	int sage = 21;
	
	void show()
	{
		System.out.println("Student Name : "+sname);
		System.out.println("Student Age : "+sage);
	}
}
public class ClassDemo {

	public static void main(String[] args) {
		Student s=new Student();
		s.show();
	}
}
