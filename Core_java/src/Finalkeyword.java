import java.util.Scanner;

class A2
{
	final int f;
	int a;
	A2()
	{
		f=10;
	}
	void getA()
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter A : ");
		a=sc.nextInt();
	}
	void putA()
	{
		System.out.print("A : "+a);
	}
}
class B2 extends A2
{
	int b;
	void getB()
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter B : ");
		b=sc.nextInt();	
	}
	void putB()
	{
		System.out.println("B : "+b);
	}
}
public class Finalkeyword {
	public static void main(String[] args) {
		B2 b1 = new B2();
		b1.getA();
		b1.putA();
		b1.getB();
		b1.putB();
	}
}
