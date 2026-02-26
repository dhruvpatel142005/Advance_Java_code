package Exception;

import java.util.Scanner;

public class Throwblock {
public static void demo()
{
	int x;
	Scanner sc = new Scanner(System.in);
	try
	{
		System.out.print("Enter X : ");
		x=sc.nextInt();
		if(x>0)
		{
			System.out.println("Squre of " +x+" is : "+x*x);
			
		}
		else
		{
			throw new Exception();
			
		}
		
	}
	catch(Exception e)  //or Also Write Throwable.This two things will include all type of exceptions.
	{
		System.out.println("Please enter Positive Number."+e);
		demo();
	}
}

	public static void main(String[] args) {
		demo();
	}
}
