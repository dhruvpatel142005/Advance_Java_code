package com.assignment;

import java.util.Scanner;

public class SwitchCase {

	public static void main(String[] args) {
		int c;
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter Your Choice.");
		System.out.println("1.Message");
		System.out.println("2.Email");
		System.out.println("3.Call");
		System.out.println("4.Exit");
		System.out.print("Enter Your Choice : ");
		c=sc.nextInt();
		
		switch(c)
		{
		case 1 : System.out.println("Message Received.");
		break;
		
		case 2 : System.out.println("Email Received.");
		break;
		
		case 3 : System.out.println("Call Received.");
		break;
		
		case 4 : System.out.println("Thank You.");
		break;
		
		
		default: System.out.println("Enter Valid Choice.");
		break;
		}
	}
}
