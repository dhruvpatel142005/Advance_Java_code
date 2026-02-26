	class A1
	{
		A1()
		{
			System.out.println("A1 Default Constructor.");
		}
		
	}
	class B1 extends A1
	{
		B1()
		{
			System.out.println("B1 Default Constructor.");
		}
	}
	class C1 extends B1
	{
		C1()
		{
			System.out.println("B1 Default Constructor.");	
		}
	}
	
public class Constructorchaining {

	public static void main(String[] args) {
		C1 c = new C1();
	}
}
