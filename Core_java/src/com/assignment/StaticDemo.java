package com.assignment;

import java.util.Scanner;

public class StaticDemo {

	static int a;
	static void test()
	{
		
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the value of A : ");
		a=sc.nextInt();	
	}
	void puta()
	{
		System.out.println("Value of a : "+a);
	}
	
	public static void main(String[] args) {
		StaticDemo sd1=new StaticDemo();
		StaticDemo sd2=new StaticDemo();
		StaticDemo sd3=new StaticDemo();
		
		sd1.test();
		sd2.test();
		sd3.test();
		
		sd1.puta();
		sd2.puta();
		sd3.puta();
	}
}
