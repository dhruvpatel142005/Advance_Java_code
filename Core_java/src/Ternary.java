import java.util.Scanner;

public class Ternary {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a,b;
		System.out.println("Enter a : ");
		a = sc.nextInt();
		System.out.println("Enter B : ");
		b = sc.nextInt();
		int max = (a>b) ? a : b;
		System.out.println("Max = "+max);
		int min = (a<b) ? a:b;
		System.out.println("Min = "+ min);
		
	}
}
