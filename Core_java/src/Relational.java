import java.util.Scanner;

public class Relational {
	public static void main(String[] args) {
		int a,b;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter A : ");
		a = sc.nextInt();
		System.out.println("Enter B : ");
		b = sc.nextInt();
		
		System.out.println("(a==b) = "+ (a==b));
		System.out.println("(a!=b) = " + (a!=b));
		System.out.println("(a<b) = " + (a<b));
		System.out.println("(a>b) = " + (a>b));
		
		
	}

}
