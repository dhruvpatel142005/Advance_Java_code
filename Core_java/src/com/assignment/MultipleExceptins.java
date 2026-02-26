package com.assignment;

import java.util.InputMismatchException;
import java.util.Scanner;

class Demo2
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
		catch(ArithmeticException e)
		{
			System.out.println("Enter Valid Number.");
			
		}
		catch(InputMismatchException e)
		{
			System.out.println("Enter Valid INput.");
			
		}
		finally
		{
			System.out.println("Your Output is Here.");
		}
	}
}
public class MultipleExceptins {
	
	
	public static void main(String[] args) {
		
		Demo2 d=new Demo2();
		d.demo();
		}
}
