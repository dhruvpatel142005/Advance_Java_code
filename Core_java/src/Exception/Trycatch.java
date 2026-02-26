package Exception;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Trycatch {
	public static void main(String[] args) {
		System.out.println("Starting ");
		try
		{
			Scanner sc = new Scanner(System.in);
			int a,b,c;
			System.out.print("Enter A : ");
			a=sc.nextInt();
			
			System.out.print("Enter B : ");
			b=sc.nextInt();
			
			c=a/b;
			System.out.println("Division : "+c);
		}
		catch(ArithmeticException e)
		{
			System.out.println("Enter Valid Number"+e);
		}
		catch(InputMismatchException e)
		{
			System.out.println("Enter Valid Number "+e);
		}
		System.out.println("End");
	}
}
