import java.util.Scanner;

public class Ifcondition3 {

	public static void main(String[] args) {
		int s1,s2,s3,rno,total;
		String name;
		double per;
		 Scanner sc = new Scanner(System.in);
		 
		 System.out.println("Enter Name : ");
		 name = sc.next();
		 System.out.println("Enter marks of Subject 1 : ");
		 s1=sc.nextInt();
		 System.out.println("Enter marks of Subject 2 : ");
		 s2 = sc.nextInt();
		 System.out.println("Enter marks of Subject 3 : ");
		 s3= sc.nextInt();
		 
		 total = s1+s2+s3;
		 per = total/3;
		 
		 System.out.println("Name of student : "+name);
		 System.out.println("Total marks of student : "+total);
		 System.out.println("Percentage of student : "+per);
		 
		 if(per>70)
		 {
			 System.out.println("Distriction");
		 }
		 else if(per>=60)
		 {
			 System.out.println("First Class");
			 
		 }
		 else if(per>=50)
		 {
			 System.out.println("Second Class");
			 
		 }
		 else if(per>40)
		 {
			System.out.println("Mand mand pass thayu tu."); 
		 }
		 else
		 {
			 System.out.println("Fail");
		 }
		 
		 
	}
}
