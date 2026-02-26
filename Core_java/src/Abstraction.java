abstract class Abs1
{
	void math1()
	{
		System.out.println("Math1 without abstract method.");
	}
	abstract void math2();
	abstract void math3();
}
class Abs2 extends Abs1
{
	void math2()
	{
		System.out.println("Math2 with abstract method.");	
	}
	void math3()
	{
		System.out.println("Math3 with abstract method.");
	}
}
public class Abstraction {

	public static void main(String[] args) {
		Abs2 a=new Abs2();
		a.math1();
		a.math2();
		a.math3();
		
	}
}