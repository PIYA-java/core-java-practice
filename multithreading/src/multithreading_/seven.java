package multithreading_;

public class seven {

	public static void main(String[] args) throws InterruptedException {
		//Two Thread using join()
		Thread2 t=new Thread2();
		Thread2 t2=new Thread2();
		
		t.start();
		t.join();
		
		t2.start();
		t2.join();
		
		System.out.println("Main Completed");

	}

}
class Thread2 extends Thread
{
	public void run()
	
	{
		for(int i=0;i<=3;i++)
		{
			try {
				Thread.sleep(4000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println(i);
		}
	}
}
