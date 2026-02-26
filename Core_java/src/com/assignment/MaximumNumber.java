package com.assignment;

import java.util.Scanner;

public class MaximumNumber {

	public static int max(int a,int b,int c) 
	{
		int max;
		
		if(a>b && a>c)
		{
			max= a;
		}
		else if(b>c)
		{
			max=b;
		}
		else
		{
			max=c;
		}
		return max;
		
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a,b,c;
		
		System.out.print("Enter Number 1 : ");
		a=sc.nextInt();
		System.out.print("Enter Number 2 : ");
		b=sc.nextInt();
		System.out.print("Enter Number 3 : ");
		c=sc.nextInt();
		
		int result = max(a,b,c);
		
		System.out.println("Maximum Number is : "+result);
	}
}
