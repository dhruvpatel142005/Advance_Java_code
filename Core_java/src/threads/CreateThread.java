package threads;

class Newthread implements Runnable    //BY implement interface
{
	Thread t;

	public Newthread()
	{
		t=new Thread(this,"Child Thread");
		t.start();
	}
	public void run() {
		for(int i=0;i<5;i++)
		{
			
			try {
				System.out.println(t +" : "+i);
				t.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		System.out.println("Child Thread Exiting");
			
		
	}
	
}

//By Extend the class
//class Newthread implements Runnable     
//{
//	public Newthread()
//	{
//		super("Child Thread");
//		t.start();
//	}
//	public void run() {
//		for(int i=0;i<5;i++)
//		{
//			
//			try {
//				System.out.println(this +" : "+i);
//				t.sleep(1000);
//			} catch (InterruptedException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
//		}
//		System.out.println("Child Thread Exiting");
//			
//		
//	}
//	
//}

public class CreateThread {

	public static void main(String[] args) throws InterruptedException {
		new Newthread();
		Thread t=Thread.currentThread();
		System.out.println(t);
		t.setName("Banko");
		t.setPriority(3);
		System.out.println(t);
		
		for(int i=0;i<5;i++)
		{
			System.out.println(t +" : "+i );
			t.sleep(1000);
		}
		System.out.println("My Thread Exiting");
	}

}

