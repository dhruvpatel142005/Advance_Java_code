
class Box
	{
	double width,height,length;
	
	   Box()
	   {
		   System.out.println("This is Default Constructor.");
		   height = 5;
		   width = 3;
		   length = 8;
	   }
	   Box(double w,double h,double d)
	   {
		   System.out.println("This is Parameterized Constructor.");
		   height = h;
		   width = w;
		   length = d;
	   }
	   Box(Box b)
	   {
		   System.out.println("This is Copy Constructor.");
		   width = b.width;
		   height = b.height;
		   length= b.length;
	   }
	   void getbox(){
		   System.out.println("Volume = "+height*width*length);
	   }
	}

public class Constructors {
	
	
	public static void main(String[] args) {
		Box b1=new Box();
		b1.getbox();
		Box b2=new Box(2,5,7);
		b2.getbox();
		Box b3=new Box(b2);
		b3.getbox();		
	}

}
