package Exception;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Throwskeyword {
public static void demo()   throws ArithmeticException,InputMismatchException
{
	int x;
	Scanner sc = new Scanner(System.in);
	
		System.out.print("Enter X : ");
		x=sc.nextInt();
		if(x>0)
		{
			System.out.println("Squre of " +x+" is : "+x*x);
			
		}
		else
		{
			throw new ArithmeticException();
			
		}
		
	
	
}

	public static void main(String[] args) {
		try
		{
			demo();
		}
		catch(ArithmeticException e)
		{
			System.out.println("Please enter Positive Number.");
			demo();
		}
		finally
		{
			System.out.println("Finally Block.");
		}
	}
}
