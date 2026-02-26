package com.filemanagement;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Student implements Serializable
{
	int sid;
	String name;
	double per;
	public Student(int sid, String name, double per) {
		super();
		this.sid = sid;
		this.name = name;
		this.per = per;
	}
	public String toString() {
		return "Student [sid=" + sid + ", name=" + name + ", per=" + per + "]";
	}
}


public class Serialization {

	public static void main(String[] args) throws IOException, ClassNotFoundException {
		Student s1=new Student(1,"Banko",80.78);
		FileOutputStream fos=new FileOutputStream("SerializationDemo");
		ObjectOutputStream oos=new ObjectOutputStream(fos);
		oos.writeObject(s1);
		oos.flush();
		oos.close();
		
		FileInputStream fis=new FileInputStream("SerializationDemo");
		ObjectInputStream ois=new ObjectInputStream(fis);
		Student s2=(Student) ois.readObject();
		System.out.println(s2);
		ois.close();
		
	}
}
