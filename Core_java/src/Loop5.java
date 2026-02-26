
public class Loop5 {
//angle design
public static void main(String[] args) {
int i,j,k;
	
	for(i=1;i<10;i++)
	{
		for(k=0;k<9-i;k++)
		{
			System.out.print(" ");
		}
		for(j=0;j<i;j++)
		{
//			System.out.print(i);
			System.out.print(j);
		}
		System.out.println();
	}
}

}
