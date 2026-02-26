
public class Loop8 {
	public static void main(String[] args) {
		int i,j,k,num;
		num = 65;
		
		for(i=0;i<=7;i++)
		{
			for(j=0;j<i;j++)
			{
				System.out.print((char)num);
				num++;
			}
			System.out.println();
		}
	}
}
