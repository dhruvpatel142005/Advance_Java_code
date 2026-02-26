package com.assignment;

import java.util.Scanner;

class InvalidAge extends Exception
{
	public InvalidAge(String msg)
	{
		super(msg);
	}
}
public class CustomException {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		try
		{
			System.out.println("Enter Your Age : ");
			int age =sc.nextInt();
			if(age<18)
			{
				throw new InvalidAge("Enter valid Age.");
			}
			 else
	            {
	                System.out.println("You are eligible.");
	            }
		}
			
		catch(InvalidAge e)
		{
			System.out.println("Error : "+e.getMessage());
		}
		finally
		{
			System.out.println("Have a Nice day.");
		}
	}
}
