interface Ifs1
{
	static void math1()
	{
		System.out.println("Math 1.");
	}
}
interface Ifs2 extends Ifs1
{
	void math2();
}
public class Interface {
	public void math2()
	{
		System.out.println("Math 2");
	}
	public static void main(String[] args) {
		Interface i = new Interface();
		Ifs1.math1();
		i.math2();
	}
}
