package threads;

public class ThreadDemo {

	public static void main(String[] args) throws InterruptedException {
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
