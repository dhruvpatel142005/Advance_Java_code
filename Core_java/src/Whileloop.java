import java.util.Scanner;

public class Whileloop {
	public static void main(String[] args) {
		int sum=0,num;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number : ");
		num=sc.nextInt();
		
		
		
		while(num>0)
		{
			sum = sum+num;
		     num--;
		}
		System.out.println(" sum = "+sum);
	}
}
