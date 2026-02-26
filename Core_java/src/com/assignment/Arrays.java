package com.assignment;

import java.util.Scanner;

public class Arrays {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);

	        System.out.print("Enter number of rows: ");
	        int rows = sc.nextInt();
	        System.out.print("Enter number of columns: ");
	        int cols = sc.nextInt();

	        int matrix1[][] = new int[rows][cols];
	        int matrix2[][] = new int[rows][cols];
	        int addition[][] = new int[rows][cols];
	        int subtraction[][] = new int[rows][cols];

	       
	        System.out.println("Enter elements of Matrix 1:");
	        for(int i = 0; i < rows; i++) {
	            for(int j = 0; j < cols; j++) {
	            	System.out.print("Enter "+i+" " +j+ " Element : ");
	                matrix1[i][j] = sc.nextInt();
	            }
	        }

	        
	        System.out.println("Enter elements of Matrix 2:");
	        for(int i = 0; i < rows; i++) {
	            for(int j = 0; j < cols; j++) {
	            	System.out.print("Enter "+i+" "+ j+ " Element : ");
	                matrix2[i][j] = sc.nextInt();
	            }
	        }

	       
	        for(int i = 0; i < rows; i++) {
	            for(int j = 0; j < cols; j++) {
	                addition[i][j] = matrix1[i][j] + matrix2[i][j];
	                subtraction[i][j] = matrix1[i][j] - matrix2[i][j];
	            }
	        }

	       
	        System.out.println("Addition of matrices:");
	        for(int i = 0; i < rows; i++) {
	            for(int j = 0; j < cols; j++) {
	                System.out.print(addition[i][j] + " ");
	            }
	            System.out.println();
	        }

	       
	        System.out.println("Subtraction of matrices:");
	        for(int i = 0; i < rows; i++) {
	            for(int j = 0; j < cols; j++) {
	                System.out.print(subtraction[i][j] + " ");
	            }
	            System.out.println();
	        }

	}
}
