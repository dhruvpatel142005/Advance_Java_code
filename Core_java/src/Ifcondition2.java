import java.util.Scanner;

public class Ifcondition2 {

	public static void main(String[] args) {
		int a,b,c;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a : ");
		a= sc.nextInt();
		System.out.println("Enter b : ");
		b= sc.nextInt();
		System.out.println("Enter C : ");
		c= sc.nextInt();
		
		
		if(a>b)
		{
			if(a>c)
			{
				System.out.println("A is max.");
			}
			else
			{
				System.out.println("C is max.");
			}
		}
		else if(b>c)
		{
			System.out.println("B is max.");
			
		}
		else 
		{
			System.out.println("C is max.");
		}
		 
	}
}
