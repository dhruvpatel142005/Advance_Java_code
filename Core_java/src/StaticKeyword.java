import java.util.Scanner;

public class StaticKeyword {

	static int a;
	void geta()
	{
		System.out.print("Enter A : ");
		Scanner sc = new Scanner(System.in);
		a=sc.nextInt();
		
	}
	void puta()
	{
		System.out.println("A : "+a);
	}
	
	public static void main(String[] args) {
		StaticKeyword s1=new StaticKeyword();
		StaticKeyword s2=new StaticKeyword();
		StaticKeyword s3=new StaticKeyword();
		
		s1.geta();
		s2.geta();
		s3.geta();
		
		s1.puta();
		s2.puta();
		s3.puta();
		
		
	}
}
