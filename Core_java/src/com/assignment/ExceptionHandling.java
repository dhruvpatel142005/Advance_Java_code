package com.assignment;

import java.util.Scanner;

class Demo1
{
	Scanner sc=new Scanner(System.in);
	public  void demo() {
		try
		{
			System.out.print("Enter Num1 : ");
			int num1=sc.nextInt();
			System.out.print("Enter Num2 : ");
			int num2=sc.nextInt();
			System.out.print("Division is : "+(num1/num2));
			
		}
		catch(Exception e)
		{
			System.out.println("Enter Valid Number."+e);
			demo();
		}
		finally
		{
			System.out.println("Your Output is Here.");
		}
	}
}
public class ExceptionHandling {
	
	
	public static void main(String[] args) {
		
		Demo1 d=new Demo1();
		d.demo();
		}
}
