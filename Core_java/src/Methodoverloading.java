
public class Methodoverloading {

	void test()
	{
		System.out.println("Method with zero argument");
	}
	void test(int a)
	{
		System.out.println("Method with one argument");
	}
	void test(int a,int b)
	{
		System.out.println("Method with two argument.");
	}
	
	public static void main(String[] args) {
		Methodoverloading ob=new Methodoverloading();
		
		ob.test();
		ob.test(10);
		ob.test(10,20);
	}
}
