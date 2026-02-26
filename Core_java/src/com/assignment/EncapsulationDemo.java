package com.assignment;

class Student1
{
	private int sid;
	private String sname;
	
	public void setid(int id)
	{
		this.sid=id;
	}
	public int getid()
	{
		return sid;
	}
	
	public void setname(String name)
	{
		this.sname=name;
	}
	public String getname()
	{
		return sname;
	}
}

public class EncapsulationDemo {

	public static void main(String[] args) {
		Student1 s=new Student1();
		
		s.setid(101);
		s.setname("Dhruv");
		
		System.out.println("Student id : "+s.getid());
		System.out.println("Student Name : "+s.getname());
		
	}
}
