import java.util.Scanner;

public class Arraysum {

	public static void main(String[] args) {
		int a[] = new int [5];
		Scanner sc = new Scanner(System.in);
		int i,j,sum=0,temp;
		
		System.out.println("Enter the Elements for Sum");
		for(i=0;i<a.length;i++)
		{
			System.out.println("Enter " +i+ " Element : ");
			a[i]= sc.nextInt();
		}
		for(i=0;i<a.length;i++)
		{
			sum = sum+a[i];
			
		}
		System.out.println("sum = "+sum);
	}

}
