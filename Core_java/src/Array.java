import java.util.Scanner;

public class Array {
		public static void main(String[] args) {
			int a[]  = new int [5];
			Scanner sc = new Scanner(System.in);
			int i;
			
			System.out.println("Enter Array.");
			for(i=0;i<a.length;i++)
			{
				System.out.print("Enter "+i+ " Array : ");
				a[i]=sc.nextInt();
				
			}
			for(i=0;i<a.length;i++)
			{
				System.out.println("a["+i+"] = "+a[i]);
			}
		
		}	
}
