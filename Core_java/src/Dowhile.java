import java.util.Scanner;

public class Dowhile {
	public static void main(String[] args) {
		int sum=0,num;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number : ");
		num=sc.nextInt();
		
		
		
		do
		{
			sum = sum+num;
		     num--;
		}		while(num>0);
		System.out.println(" sum = "+sum);
	}
}
