package com.assignment;

import java.util.Scanner;

public class StringMethods {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter String1 : ");
		String s1=sc.next();
		System.out.print("Enter String2 : ");
		String s2=sc.next();
		
		if(s1.equals(s2))
		{
			System.out.println("This Strings are equal.");
		}
		else 
		{
            System.out.println("Thia  Strings are not equal.");
        }
		
		
		int result = s1.compareTo(s2);
		if(result == 0) {
            System.out.println("Both Strings are equal.");
        } 
        else if(result > 0) {
            System.out.println("First string is greater.");
        } 
        else {
            System.out.println("First string is smaller.");
        }
	}
}
