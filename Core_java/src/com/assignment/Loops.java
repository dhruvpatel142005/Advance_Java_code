package com.assignment;

import java.util.Scanner;

public class Loops {
	public static void main(String[] args) {
		
        int first = 0, second = 1, next,n;
        
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number of terms: ");
        n = sc.nextInt();

        System.out.print("Fibonacci Series: ");

        if (n >= 1) 
        {
            System.out.print(first + " ");
        }
        if (n >= 2) 
        {
            System.out.print(second + " ");
        }

        for (int i = 3; i <= n; i++)
        {
            next = first + second;
            System.out.print(next + " ");
            first = second;
            second = next;
        }
   }
}

