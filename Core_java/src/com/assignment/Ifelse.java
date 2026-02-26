package com.assignment;

import java.util.Scanner;

public class Ifelse {

	public static void main(String[] args) {
		int num;
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter a Number : ");
		num=sc.nextInt();
		
		if(num%2==0)
		{
			System.out.println("Given Number is Even.");
		}
		else
		{
			System.out.println("Given Number is Odd.");
		}
		
	}
}
