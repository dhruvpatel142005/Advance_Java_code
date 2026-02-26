import java.util.Scanner;

public class Ascendingorder {
	public static void main(String[] args) {
		int a[] = new int [5];
		Scanner sc = new Scanner(System.in);
		int i,j,sum=0,temp;
		
		System.out.println("Enter the Elements : ");
		for(i=0;i<a.length;i++)
		{
			System.out.println("Enter " +i+ " Element : ");
			a[i]= sc.nextInt();
		}
		for(i=0;i<a.length;i++)
		{
			for(j=i+1;j<a.length;j++)
			{
				if(a[i]>a[j])
				{
					temp = a[i];
					a[i]=a[j];
					a[j]=temp;
				}
					
			}
			
		}
		System.out.println("Array in Ascending Order : ");
		for(i=0;i<a.length;i++)
		{
			
			System.out.println("a["+i+"] = "+a[i]);
		}
		
		for(i=0;i<a.length;i++)
		{
			for(j=i+1;j<a.length;j++)
			{
				if(a[i]<a[j])
				{
					temp = a[i];
					a[i]=a[j];
					a[j]=temp;
				}
					
			}
			
		}
		
		System.out.println("Array in Descending Order : ");
		for(i=0;i<a.length;i++)
		{
			
			System.out.println("a["+i+"] = "+a[i]);
		}
		
	}
}
