package package1;

public class Parentclass {
	public Parentclass()
	{
		Protection p=new Protection();
		System.out.println("Parent class Constructor.");
		System.out.println("n: "+p.n);
		System.out.println("n_pub: "+p.n_pub);
//		System.out.println("n_pri: "+p.n_pri);
		System.out.println("n_pro: "+p.n_pro);
	}
}
