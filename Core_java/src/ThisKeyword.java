
class Student{
		int rno;
		String sname;
		
		public Student()
		{
			System.out.println("Default Constructor.");
		}

		public Student(int rno, String sname) {
			this();// Ready made object for call default constructor.
		
			System.out.println("Parameterized Constructor.");
			this.rno = rno;
			this.sname = sname;
			
		}
		
		
	}

public class ThisKeyword {
	
	public static void main(String[] args) {
		Student s1 = new Student (1,"Banko");
	}
}
