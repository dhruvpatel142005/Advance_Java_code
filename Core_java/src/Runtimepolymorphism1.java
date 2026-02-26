class X1
{
	void show()
	{
		System.out.println("A1 method");
	}
}
class Y1 extends X1
{
	void show()
	{
		System.out.println("B1 Method.");
		
	}
}
class Z1 extends Y1
{
	void show()
	{
		System.out.println("C1 method.");
	}
}
public class Runtimepolymorphism1 {

	public static void main(String[] args) {
		Z1 c=new Z1();
		c.show();
	}
}
