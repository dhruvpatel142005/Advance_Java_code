	class First
	{
		First()
		{
			System.out.println("A1 Default Constructor.");
		}
		void show() {
			System.out.println("A1 method ");
		}
		
	}
	class Second extends First
	{
		Second()
		{
			System.out.println("B1 Default Constructor.");
		}
		void show()
		{
			super.show();
			System.out.println("B1 method");
		}
	}
	class Third extends Second
	{
		Third()
		{
			System.out.println("B1 Default Constructor.");	
		}
		void show()
		{
			super.show();
			System.out.println("C1 method");
		}
	}
public class Methodoverriding {

	public static void main(String[] args) {
		Third c= new Third();
		c.show();
	}
}
