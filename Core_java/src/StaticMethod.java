
public class StaticMethod {
	
	static int a=10;
	static int b;
	
	static void math(int x)
	{
		System.out.println(" A : "+a);
		System.out.println(" b : "+b);
		System.out.println(" X : "+x);
		
	}
	static
	{
		System.out.println("Static block initilized");
		b=a+4;
	}
	
	{
		System.out.println("Block 1.");
	}
	

	public static void main(String[] args) {
		
		StaticMethod s1 = new StaticMethod();
		s1.math(12);
	}
	{
		System.out.println("Block 2.");
	}

}
